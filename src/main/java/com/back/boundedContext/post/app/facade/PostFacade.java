package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.post.app.support.PostSupport;
import com.back.boundedContext.post.app.usecase.PostSyncMemberUseCase;
import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class PostFacade {

    private final PostWriteUseCase postWriteUseCase;
    private final PostSyncMemberUseCase postSyncMemberUseCase;
    private final PostSupport postSupport;

    public RsData<Post> write(PostMember author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    public void syncMember(MemberDto memberDto) {
        postSyncMemberUseCase.syncMember(memberDto);
    }


    public Optional<Post> findById(int id) {
        return postSupport.findById(id);
    }

    public long count() {
        return postSupport.count();
    }

    public Optional<PostMember> findByUsername(String username) {
        return postSupport.findByUsername(username);
    }
}
