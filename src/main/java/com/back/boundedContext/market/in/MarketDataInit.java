package com.back.boundedContext.market.in;

import com.back.boundedContext.market.app.facade.MarketFacade;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.shared.post.dto.post.PostInfo;
import com.back.shared.post.out.PostApiClient;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

import java.util.Comparator;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class MarketDataInit {

    private final PostApiClient postApiClient;
    private final MarketFacade marketFacade;

    @Bean
    @Order(3)
    public ApplicationRunner marketDataInitApplicationRunner() {
        return args -> makeBaseProducts();
    }


    public void makeBaseProducts() {
        if (marketFacade.productsCount() > 0) {
            return;
        }

        List<PostInfo> posts = postApiClient.getItems()
                .stream()
                .sorted(Comparator.comparingInt(PostInfo::id))
                .toList();

        for (PostInfo post : posts) {
            String username = switch (post.id()) {
                case 1, 2, 3 -> "user1";
                case 4, 5 -> "user2";
                case 6 -> "user3";
                default -> throw new IllegalStateException("잘못된 게시글 ID");
            };

            MarketMember seller = marketFacade
                    .findMemberByUsername(username)
                    .orElseThrow();

            long price = 10_000L + (post.id() - 1) * 5_000L;

            marketFacade.createProduct(
                    seller,
                    "Post",
                    post.id(),
                    post.title(),
                    post.content(),
                    price,
                    price
            );
        }
    }
}