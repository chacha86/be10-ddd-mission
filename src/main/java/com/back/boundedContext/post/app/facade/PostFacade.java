package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PostFacade {
    private final PostRepository postRepository;
    private final PostMemberRepository postMemberRepository;

    private final PostWriteUseCase postWriteUseCase;


    @Transactional
    public RsData<Post> write(Member author, String title, String content){
        return postWriteUseCase.write(author, title, content);
    }

    @Transactional(readOnly = true)
    public long count() {
        return postRepository.count();
    }

    @Transactional(readOnly = true)
    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }

    @Transactional
    public RsData<PostMember> syncMember(int id, LocalDateTime createDate, LocalDateTime modifyDate, String username, String password, String nickname){
        PostMember postmember = postMemberRepository.save(new PostMember(id, createDate, modifyDate, username, password, nickname));
        return new RsData<>("201-3", "맴버 복사 저장 완료", postmember);
    }
}
