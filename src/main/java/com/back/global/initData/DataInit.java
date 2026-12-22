package com.back.global.initData;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.useCase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.post.app.query.PostQueryService;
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
    private final MemberFacade memberFacade;
    private final PostWriteUseCase postWriteUseCase;
    private final PostQueryService postQueryService;

    public DataInit(@Lazy DataInit self, MemberFacade memberFacade, PostWriteUseCase postWriteUseCase, PostQueryService postQueryService) {
        this.self = self;
        this.memberFacade = memberFacade;
        this.postWriteUseCase = postWriteUseCase;
        this.postQueryService = postQueryService;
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
        if (memberFacade.count() > 0) return;

        Member systemMember = memberFacade.join("system", "1234", "시스템");
        Member holdingMember = memberFacade.join("holding", "1234", "홀딩");
        Member adminMember = memberFacade.join("admin", "1234", "관리자");
        Member user1Member = memberFacade.join("user1", "1234", "유저1");
        Member user2Member = memberFacade.join("user2", "1234", "유저2");
        Member user3Member = memberFacade.join("user3", "1234", "유저3");

    }

    @Transactional
    public void makeBasePosts() {

        Member user1 = memberFacade.findByUsername("user1").orElseThrow();
        Member user2 = memberFacade.findByUsername("user2").orElseThrow();
        Member user3 = memberFacade.findByUsername("user3").orElseThrow();

        postWriteUseCase.write(user1, "제목1", "내용1");
        postWriteUseCase.write(user1, "제목2", "내용2");
        postWriteUseCase.write(user1, "제목3", "내용3");

        postWriteUseCase.write(user2, "제목4", "내용4");
        postWriteUseCase.write(user2, "제목5", "내용5");

        postWriteUseCase.write(user3, "제목6", "내용6");
    }

    @Transactional
    public void makeBaseComments() {
        List<Post> posts = postQueryService.findAll();

        Post post1 = posts.get(0);
        Post post2 = posts.get(1);
        Post post3 = posts.get(2);
        Post post4 = posts.get(3);

        if (!post1.getCommentList().isEmpty()) return;

        Member user1 = memberFacade.findByUsername("user1").orElseThrow();
        Member user2 = memberFacade.findByUsername("user2").orElseThrow();
        Member user3 = memberFacade.findByUsername("user3").orElseThrow();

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