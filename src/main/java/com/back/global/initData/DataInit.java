package com.back.global.initData;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.app.facade.MemberServiceFacade;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.app.PostServiceFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.transaction.annotation.Transactional;

@Configuration
@Slf4j
public class DataInit {
    private final DataInit self;
    private final MemberServiceFacade memberServiceFacade;
    private final PostServiceFacade postServiceFacade;

    public DataInit(
            @Lazy DataInit self,
            MemberServiceFacade memberServiceFacade,
            PostServiceFacade postServiceFacade
    ) {
        this.self = self;
        this.memberServiceFacade = memberServiceFacade;
        this.postServiceFacade = postServiceFacade;
    }

    @Bean
    public ApplicationRunner baseInitDataRunner() {
        return args -> {
            self.makeBaseMembers();
            self.makeBasePosts();
            self.makeBasePostComments();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberServiceFacade.count() > 0) return;

        Member systemMember = memberServiceFacade.join("system", "1234", "시스템");
        Member holdingMember = memberServiceFacade.join("holding", "1234", "홀딩");
        Member adminMember = memberServiceFacade.join("admin", "1234", "관리자");
        Member user1Member = memberServiceFacade.join("user1", "1234", "유저1");
        Member user2Member = memberServiceFacade.join("user2", "1234", "유저2");
        Member user3Member = memberServiceFacade.join("user3", "1234", "유저3");
    }

    @Transactional
    public void makeBasePosts() {
        if (postServiceFacade.count() > 0) return;

        Member user1Member = memberServiceFacade.findByUsername("user1").get();
        Member user2Member = memberServiceFacade.findByUsername("user2").get();
        Member user3Member = memberServiceFacade.findByUsername("user3").get();

        Post post1 = postServiceFacade.write(user1Member, "제목1", "내용1");
        Post post2 = postServiceFacade.write(user1Member, "제목2", "내용2");
        Post post3 = postServiceFacade.write(user1Member, "제목3", "내용3");
        Post post4 = postServiceFacade.write(user2Member, "제목4", "내용4");
        Post post5 = postServiceFacade.write(user2Member, "제목5", "내용5");
        Post post6 = postServiceFacade.write(user3Member, "제목6", "내용6");
    }

    @Transactional
    public void makeBasePostComments() {
        Post post1 = postServiceFacade.findById(1).get();
        Post post2 = postServiceFacade.findById(2).get();
        Post post3 = postServiceFacade.findById(3).get();
        Post post4 = postServiceFacade.findById(4).get();
        Post post5 = postServiceFacade.findById(5).get();
        Post post6 = postServiceFacade.findById(6).get();

        Member user1Member = memberServiceFacade.findByUsername("user1").get();
        Member user2Member = memberServiceFacade.findByUsername("user2").get();
        Member user3Member = memberServiceFacade.findByUsername("user3").get();

        if (post1.hasComments()) return;

        post1.addComment(user1Member, "댓글1");
        post1.addComment(user2Member, "댓글2");
        post1.addComment(user3Member, "댓글3");

        post2.addComment(user2Member, "댓글4");
        post2.addComment(user2Member, "댓글5");

        post3.addComment(user3Member, "댓글6");
        post3.addComment(user3Member, "댓글7");

        post4.addComment(user1Member, "댓글8");
    }
}