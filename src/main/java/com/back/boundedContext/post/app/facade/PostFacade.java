package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.query.PostQueryService;
import com.back.boundedContext.post.app.useCase.PostCommentWriteUseCase;
import com.back.boundedContext.post.app.useCase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostComment;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.repository.PostMemberRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PostFacade {

    private final PostWriteUseCase postWriteUseCase;
    private final PostCommentWriteUseCase postCommentWriteUseCase;
    private final PostQueryService postQueryService;
    private final PostMemberRepository postMemberRepository;

    @Transactional
    public RsData<Post> write(PostMember author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    @Transactional
    public PostComment writeComment(Post post, Member author, String content) {
        return postCommentWriteUseCase.writeComment(post, author, content);
    }

    @Transactional
    public void syncMember(MemberInfo memberInfo) {

        PostMember postMember =
                new PostMember(memberInfo);

        postMemberRepository.save(postMember);

    }

    public Optional<PostMember> findMemberByUsername(String username) {
        return postQueryService.findMemberByUsername(username);
    }

    public long count() {
        return postQueryService.count();
    }

    public List<Post> findAll() {
        return postQueryService.findAll();
    }
}
