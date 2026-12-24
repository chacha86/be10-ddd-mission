package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Configuration
public class PostDataInit {

    private final PostDataInit self;
    private final PostFacade postFacade;

    public PostDataInit(
            @Lazy PostDataInit self,
            PostFacade postFacade
    ) {
        this.self = self;
        this.postFacade = postFacade;
    }

    @Bean
    @Order(2)
    public ApplicationRunner postDataInitRunner() {
        return args -> {
            self.makeBasePosts();
            self.makeBaseComments();
        };
    }

    @Transactional
    public void makeBasePosts() {
        if (postFacade.count() > 0) return;

        PostMember user1 = postFacade.findMemberByUsername("user1").orElseThrow();
        PostMember user2 = postFacade.findMemberByUsername("user2").orElseThrow();
        PostMember user3 = postFacade.findMemberByUsername("user3").orElseThrow();

        postFacade.write(user1, "제목1", "내용1");
        postFacade.write(user1, "제목2", "내용2");
        postFacade.write(user1, "제목3", "내용3");
        postFacade.write(user2, "제목4", "내용4");
        postFacade.write(user2, "제목5", "내용5");
        postFacade.write(user3, "제목6", "내용6");
    }

    @Transactional
    public void makeBaseComments() {
        List<Post> posts = postFacade.findAll();

        Post post1 = posts.get(0);
        Post post2 = posts.get(1);
        Post post3 = posts.get(2);
        Post post4 = posts.get(3);

        if (!post1.getCommentList().isEmpty()) return;

        PostMember user1 = postFacade.findMemberByUsername("user1").orElseThrow();
        PostMember user2 = postFacade.findMemberByUsername("user2").orElseThrow();
        PostMember user3 = postFacade.findMemberByUsername("user3").orElseThrow();

        post1.addComment(user1, "댓글1");
        post1.addComment(user2, "댓글2");
        post1.addComment(user3, "댓글3");

        post2.addComment(user2, "댓글4");
        post2.addComment(user2, "댓글5");

        post3.addComment(user3, "댓글6");
        post3.addComment(user1, "댓글7");

        post4.addComment(user1, "댓글8");
    }
}