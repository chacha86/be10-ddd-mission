package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.post.app.query.PostQueryService;
import com.back.boundedContext.post.app.useCase.PostSyncMemberUseCase;
import com.back.boundedContext.post.app.useCase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.global.exception.DomainException;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberInfo;
import com.back.shared.post.dto.post.PostInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostFacade {

    private final PostQueryService postQueryService;
    private final PostSyncMemberUseCase postSyncMemberUseCase;
    private final PostWriteUseCase postWriteUseCase;

    @Transactional
    public PostMember syncMember(MemberInfo memberInfo) {
        return postSyncMemberUseCase.syncMember(memberInfo);
    }

    @Transactional
    public RsData<Post> write(PostMember author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    public long count() {
        return postQueryService.count();
    }

    public List<Post> findAll() {
        return postQueryService.findAll();
    }

    public Optional<Post> findById(int id) {
        return postQueryService.findById(id);
    }

    public Optional<PostMember> findMemberByUsername(String username) {
        return postQueryService.findMemberByUsername(username);
    }

    public List<PostInfo> getItems() {
        return postQueryService.findByOrderByIdDesc()
                .stream()
                .map(PostInfo::fromPost)
                .toList();
    }

    public PostInfo getItem(int id) {
        return postQueryService.findById(id)
                .map(PostInfo::fromPost)
                .orElseThrow(() -> new DomainException(
                        "404-1", "게시글이 존재하지 않습니다"));
    }
}