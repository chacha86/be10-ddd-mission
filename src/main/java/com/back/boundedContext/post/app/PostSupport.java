package com.back.boundedContext.post.app;

import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PostSupport {
    private final PostRepository postRepository;
    private final PostMemberRepository postMemberRepository;

    /**
     * 전체 게시글 수를 조회합니다.
     *
     * @return 전체 게시글 수
     */
    public long count() {
        return postRepository.count();
    }

    /**
     * 게시글 ID로 게시글을 조회합니다.
     *
     * @param id 게시글 ID
     * @return 게시글을 찾으면 해당 게시글을 담은 {@code Optional}, 없으면 {@code Optional.empty()}
     */
    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }


    public Optional<PostMember> findMemberByUsername(String username) {
        return postMemberRepository.findByUsername(username);
    }

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public List<Post> findByOrderByIdDesc() {
        return postRepository.findByOrderByIdDesc();
    }
}
