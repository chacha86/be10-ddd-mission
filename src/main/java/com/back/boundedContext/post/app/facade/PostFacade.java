package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.post.app.support.PostSupport;
import com.back.boundedContext.post.app.usecase.PostSyncUseCase;
import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostFacade {

    private final PostRepository postRepository;
    private final PostWriteUseCase postWriteUseCase;
    private final PostSyncUseCase postSyncUseCase;
    private final PostMemberRepository postMemberRepository;
    private final PostSupport postSupport;


    @Transactional
    public RsData<Post> write (PostMember author, String title, String content){
        return postWriteUseCase.write(author, title, content);
    }

    @Transactional
    public PostMember syncMember(MemberDto member) {
        return postSyncUseCase.syncMember(member);
    }

    @Transactional(readOnly = true)
    public Optional<PostMember> findMemberByUsername(String username) {
        return postSupport.findMemberByUsername(username);

    }

    @Transactional(readOnly = true)
    public List<Post> findByOrderByIdDesc() {
        return postSupport.findByOrderByIdDesc();
    }

    @Transactional(readOnly = true)
    public long count() {
        return postSupport.count();
    }

    @Transactional(readOnly = true)
    public Optional<Post> findById(int id) {
        return postSupport.findById(id);
    }


}
