package com.back.boundedContext.post.app;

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

/**
 * 게시글 도메인의 기능을 외부에 제공하는 진입점입니다.
 */
@Service
@RequiredArgsConstructor
public class PostFacade {

    private final PostSupport postSupport;
    private final PostSyncMemberUseCase postSyncMemberUseCase;
    private final PostWriteUseCase postWriteUseCase;

    @Transactional(readOnly = true)
    public long count() {
        return postSupport.count();
    }

    @Transactional(readOnly = true)
    public Optional<Post>  findById(int id) {
        return postSupport.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<PostMember> findMemberByUsername(String username) {
        return postSupport.findMemberByUsername(username);
    }

    @Transactional(readOnly = true)
    public List<Post> findByOrderByIdDesc() {
        return postSupport.findByOrderByIdDesc();
    }

    /**
     * 게시글을 작성 요청은 postWriteUseCase에 위임하고, 게시글 저장과 이벤트 발행을 하나의 트랜잭션으로 관리합니다.
     *
     * @param author 게시글 작성자
     * @param title 게시글 제목
     * @param content 게시글 내용
     * @return 게시글 엔티티
     */
    @Transactional
    public RsData<Post> write(PostMember author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }

    /**
     * 새로 가입한 사용자를 POST 도메인에서 사용할 POST_MEMBER 테이블에 저장하거나
     * 사용자 정보가 변경된 경우 동기화합니다.
     *
     * @param member 신규 사용자 정보
     * @return POST_MEMBER에 저장된 객체
     */
    @Transactional
    public PostMember syncMember(MemberDto member) {
        return postSyncMemberUseCase.syncMember(member);
    }


}
