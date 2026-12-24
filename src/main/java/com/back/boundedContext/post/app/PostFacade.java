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

import java.util.Optional;

/**
 * 게시글 도메인의 기능을 외부에 제공하는 진입점입니다.
 */
@Service
@RequiredArgsConstructor
public class PostFacade {

    private final PostRepository postRepository;
    private final PostWriteUseCase postWriteUseCase;
    private final PostMemberRepository postMemberRepository;

    /**
     * 전체 게시글 수를 조회합니다.
     *
     * @return 전체 게시글 수
     */
    @Transactional(readOnly = true)
    public long count() {
        return postRepository.count();
    }

    /**
     * 게시글을 작성 요청은 postWriteUseCase에 위임하고,
     * 게시글 저장과 이벤트 발행을 하나의 트랜잭션으로 관리합니다.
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
     * 게시글 ID로 게시글을 조회합니다.
     *
     * @param id 게시글 ID
     * @return 게시글을 찾으면 해당 게시글을 담은 {@code Optional}, 없으면 {@code Optional.empty()}
     */
    @Transactional(readOnly = true)
    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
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
        PostMember postMember = new PostMember(
                member.getId(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getUsername(),
                "",
                member.getNickname(),
                member.getActivityScore()
        );

        return postMemberRepository.save(postMember);
    }

    @Transactional(readOnly = true)
    public Optional<PostMember> findMemberByUsername(String username) {
        return postMemberRepository.findByUsername(username);
    }
}