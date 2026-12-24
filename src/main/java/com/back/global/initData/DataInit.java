package com.back.global.initData;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.boundedContext.post.app.useCase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.rsData.RsData;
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
    private final MemberFacade memberFacade;
    private final PostFacade postFacade;
    private final PostWriteUseCase postWriteUseCase;

    public DataInit(
            @Lazy DataInit self,
            MemberFacade memberFacade,
            PostFacade postFacade,
            PostWriteUseCase postWriteUseCase
    ) {
        this.self = self;
        this.memberFacade = memberFacade;
        this.postFacade = postFacade;
        this.postWriteUseCase = postWriteUseCase;
    }

    @Bean
    public ApplicationRunner baseInitDataRunner() {
        return args -> {
            self.makeBaseMembers();
            self.makeBasePosts();
        };
    }

    @Transactional
    public void makeBaseMembers() {
        if (memberFacade.count() > 0) return;

        Member systemMember = memberFacade.join("system", "1234", "시스템").getData();
        Member holdingMember = memberFacade.join("holding", "1234", "홀딩").getData();
        Member adminMember = memberFacade.join("admin", "1234", "관리자").getData();
        Member user1Member = memberFacade.join("user1", "1234", "유저1").getData();
        Member user2Member = memberFacade.join("user2", "1234", "유저2").getData();
        Member user3Member = memberFacade.join("user3", "1234", "유저3").getData();
    }

    @Transactional
    public void makeBasePosts() {
        if (postFacade.count() > 0) return;

        PostMember user1Member = postFacade.findByUsername("user1").get();
        PostMember user2Member = postFacade.findByUsername("user2").get();
        PostMember user3Member = postFacade.findByUsername("user3").get();

        RsData<Post> rs = postFacade.write(user1Member, "안녕", "내용");
        log.debug("=== 결과 메시지 === " + rs.getMsg());

        Post post1 = postWriteUseCase.write(user1Member, "제목1", "내용1").getData();
        Post post2 = postWriteUseCase.write(user1Member, "제목2", "내용2").getData();
        Post post3 = postWriteUseCase.write(user1Member, "제목3", "내용3").getData();
        Post post4 = postWriteUseCase.write(user2Member, "제목4", "내용4").getData();
        Post post5 = postWriteUseCase.write(user2Member, "제목5", "내용5").getData();
        Post post6 = postWriteUseCase.write(user3Member, "제목6", "내용6").getData();
    }

    @Transactional
    public void makeBasePostComments() {
        Post post1 = postFacade.findById(1).get();
        Post post2 = postFacade.findById(2).get();
        Post post3 = postFacade.findById(3).get();
        Post post4 = postFacade.findById(4).get();
        Post post5 = postFacade.findById(5).get();
        Post post6 = postFacade.findById(6).get();

        PostMember user1Member = postFacade.findByUsername("user1").get();
        PostMember user2Member = postFacade.findByUsername("user2").get();
        PostMember user3Member = postFacade.findByUsername("user3").get();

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