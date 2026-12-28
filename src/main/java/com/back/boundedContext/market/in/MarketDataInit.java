package com.back.boundedContext.market.in;

import com.back.boundedContext.market.app.facade.MarketFacade;
import com.back.boundedContext.market.domain.entity.Cart;
import com.back.boundedContext.market.domain.entity.MarketMember;
import com.back.boundedContext.market.domain.entity.Order;
import com.back.boundedContext.market.domain.entity.Product;
import com.back.shared.post.dto.post.PostInfo;
import com.back.shared.post.out.PostApiClient;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Configuration
public class MarketDataInit {

    private final PostApiClient postApiClient;
    private final MarketFacade marketFacade;
    private final MarketDataInit self;

    public MarketDataInit(
            PostApiClient postApiClient,
            MarketFacade marketFacade,
            @Lazy MarketDataInit self
    ) {
        this.postApiClient = postApiClient;
        this.marketFacade = marketFacade;
        this.self = self;
    }

    @Bean
    @org.springframework.core.annotation.Order(3)
    public ApplicationRunner marketDataInitApplicationRunner() {
        return args -> {
            makeBaseProducts();
            self.makeBaseCartItems();
            self.makeBaseOrders();
            self.makeBasePaidOrders();
        };
    }

    @Transactional
    public void makeBasePaidOrders() {

        Order order1 = marketFacade.findOrderById(1)
                .orElseThrow();

        if (order1.isPaid()) return;

        marketFacade.requestPayment(order1, 0);

    }

    @Transactional
    public void makeBaseOrders() {
        if (marketFacade.ordersCount() > 0) return;

        MarketMember user1 = marketFacade.findMemberByUsername("user1").get();
        MarketMember user2 = marketFacade.findMemberByUsername("user2").get();
        MarketMember user3 = marketFacade.findMemberByUsername("user3").get();

        Cart cart1 = marketFacade.findCartByBuyer(user1).get();
        Cart cart2 = marketFacade.findCartByBuyer(user2).get();
        Cart cart3 = marketFacade.findCartByBuyer(user3).get();

        marketFacade.createOrder(cart1);
        marketFacade.createOrder(cart2);
        marketFacade.createOrder(cart3);

        for (int i = 1; i <= 4; i++) {
            Product product = marketFacade.findProductById(i).get();
            cart1.addItem(product);
        }
    }

    @Transactional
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
                    post.getModelTypeCode(),
                    post.id(),
                    post.title(),
                    post.content(),
                    price,
                    price
            );
        }
    }

    @Transactional
    public void makeBaseCartItems() {

        MarketMember user1 = marketFacade.findMemberByUsername("user1").orElseThrow();
        MarketMember user2 = marketFacade.findMemberByUsername("user2").orElseThrow();
        MarketMember user3 = marketFacade.findMemberByUsername("user3").orElseThrow();

        Cart cart1 = marketFacade.findCartByBuyer(user1).orElseThrow();
        Cart cart2 = marketFacade.findCartByBuyer(user2).orElseThrow();
        Cart cart3 = marketFacade.findCartByBuyer(user3).orElseThrow();

        if (cart1.hasItems()) {
            return;
        }

        Product product1 = marketFacade.findProductById(1).orElseThrow();
        Product product2 = marketFacade.findProductById(2).orElseThrow();
        Product product3 = marketFacade.findProductById(3).orElseThrow();
        Product product4 = marketFacade.findProductById(4).orElseThrow();

        cart1.addItem(product1);
        cart1.addItem(product2);
        cart1.addItem(product3);
        cart1.addItem(product4);

        cart2.addItem(product1);
        cart2.addItem(product2);
        cart2.addItem(product3);

        cart3.addItem(product1);
        cart3.addItem(product2);
    }
}