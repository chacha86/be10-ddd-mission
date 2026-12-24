package com.back.boundedContext.post.app.facade;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.usecase.PostWriteUseCase;
import com.back.boundedContext.post.domain.Post;
import com.back.boundedContext.post.domain.PostMember;
import com.back.boundedContext.post.out.PostMemberRepository;
import com.back.boundedContext.post.out.PostRepository;
import com.back.global.rsData.RsData;
import com.back.shared.member.dto.MemberDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostFacade {
    private final PostRepository postRepository;
    private final PostWriteUseCase postWriteUseCase;
    private final PostMemberRepository postMemberRepository;

    @Transactional
    public RsData<Post> write(PostMember author, String title, String content) {
        return postWriteUseCase.write(author, title, content);
    }
    public long count() {
        return postRepository.count();
    }

    public Optional<Post> findById(int id) {
        return postRepository.findById(id);
    }

    public Optional<PostMember> findByUsername(String username) {
        return postMemberRepository.findByUsername(username);
    }


    //복제본 PostMemebr repository saving transaction being called by MemberJoinedEvent every time member is created but currently just being
    // copied when they are created so their fields never get updated and perhaps don't get deleted either? -- 18강
    @Transactional
    public PostMember syncMember(MemberDto member) {
        PostMember postMember = new PostMember(
                member.getId(),
                member.getUsername(),
                "",
                member.getNickname(),
                member.getCreateDate(),
                member.getModifyDate(),
                member.getActivityScore()
        );

        //18강 set these fields using setters instead of including on them when creating constructors in the first place bc
        //id and time should be the same as the og member class so you get the member's and set it when copying to PostMember

        //and from 19 no longer using setters
//        postMember.setId(member.getId());
//        postMember.setCreateDate(member.getCreateDate());
//        postMember.setModifyDate(member.getModifyDate());

        return postMemberRepository.save(postMember);
    }
}