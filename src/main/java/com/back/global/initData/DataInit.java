package com.back.global.initData;

import com.back.boundedContext.member.entity.Member;
import com.back.boundedContext.post.entity.Post;
import com.back.boundedContext.member.service.MemberService;
import com.back.boundedContext.post.service.PostService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Configuration
@Slf4j
public class DataInit {

    private final DataInit self;
    private final MemberService memberService;
    private final PostService postService;

    public DataInit(@Lazy DataInit self, MemberService memberService, PostService postService) {
        this.self = self;
        this.memberService = memberService;
        this.postService = postService;
    }

    @Bean
    public ApplicationRunner baseInitDataRunner() {
        return args -> {
            self.makeBaseMembers();
            self.makeBasePosts();
            self.makeBaseComments();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberService.count() > 0) return;

        Member systemMember = memberService.join("system", "1234", "시스템");
        Member holdingMember = memberService.join("holding", "1234", "홀딩");
        Member adminMember = memberService.join("admin", "1234", "관리자");
        Member user1Member = memberService.join("user1", "1234", "유저1");
        Member user2Member = memberService.join("user2", "1234", "유저2");
        Member user3Member = memberService.join("user3", "1234", "유저3");

    }

    @Transactional
    public void makeBasePosts() {

        if (postService.count() > 0) return;

        Member user1 = memberService.findByUsername("user1").orElseThrow();
        Member user2 = memberService.findByUsername("user2").orElseThrow();
        Member user3 = memberService.findByUsername("user3").orElseThrow();

        postService.write(user1, "제목1", "내용1");
        postService.write(user1, "제목2", "내용2");
        postService.write(user1, "제목3", "내용3");

        postService.write(user2, "제목4", "내용4");
        postService.write(user2, "제목5", "내용5");

        postService.write(user3, "제목6", "내용6");
    }

    @Transactional
    public void makeBaseComments() {
        List<Post> posts = postService.findAll();

        Post post1 = posts.get(0);
        Post post2 = posts.get(1);
        Post post3 = posts.get(2);
        Post post4 = posts.get(3);

        if (!post1.getCommentList().isEmpty()) return;

        Member user1 = memberService.findByUsername("user1").orElseThrow();
        Member user2 = memberService.findByUsername("user2").orElseThrow();
        Member user3 = memberService.findByUsername("user3").orElseThrow();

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