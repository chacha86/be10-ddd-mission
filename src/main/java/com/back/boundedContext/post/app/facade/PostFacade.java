package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.domain.MemberDto;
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
    public RsData<Post> write(PostMember author, String title, String content){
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

    @Transactional(readOnly = true)
    public Optional<PostMember> findByUsername(String username){
        return postMemberRepository.findByUsername(username);
    }

    @Transactional
    public RsData<PostMember> syncMember(MemberDto  memberDto){
        PostMember postmember = postMemberRepository.save(new PostMember(
                memberDto.getId(),
                memberDto.getCreateDate(),
                memberDto.getModifyDate(),
                memberDto.getUsername(),
                "",
                memberDto.getNickname(),
                memberDto.getActivityScore()
                ));
        return new RsData<>("201-3", "맴버 복사 저장 완료", postmember);
    }
}
