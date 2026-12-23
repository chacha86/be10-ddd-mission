package com.back.boundedContext.member.app;

import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.member.domain.MemberPolicy;
import com.back.boundedContext.member.out.MemberRepository;
import com.back.global.rsData.RsData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * 회원 도메인의 기능을 외부에 제공하는 진입점입니다.
 * 회원 관련 요청을 받아 유스케이스에 위임하거나 조회를 수행하며 트랜잭션을 관리합니다.
 */
@Service
@RequiredArgsConstructor
public class MemberFacade {
    private final MemberRepository memberRepository;
    private final MemberJoinUseCase memberJoinUseCase;
    private final MemberPolicy memberPolicy;

    /**
     * 전체 회원 수를 조회합니다.
     *
     * @return 전체 회원 수
     */
    @Transactional(readOnly = true)
    public long count() {
        return memberRepository.count();
    }

    /**
     * 신규 회원을 등록합니다.
     *
     * @param username 사용자 이름
     * @param password 비밀번호
     * @param nickname 닉네임
     * @return 등록된 회원
     */
    @Transactional
    public RsData<Member> join(String username, String password, String nickname) {
        return memberJoinUseCase.join(username, password, nickname);
    }

    /**
     * 사용자 이름으로 회원을 조회합니다.
     *
     * @param username 사용자 이름
     * @return 회원을 찾으면 해당 회원을 담은 {@code Optional}, 없으면 {@code Optional.empty()}
     */
    @Transactional(readOnly = true)
    public Optional<Member> findByUsername(String username) {
        return memberRepository.findByUsername(username);
    }

    /**
     * 회원 ID로 회원을 조회합니다.
     *
     * @param id 회원 ID
     * @return ID로 조회된 사용자가 있으면 {@code Optional}, 없으면 {@code Optional.empty()}
     */
    @Transactional(readOnly = true)
    public Optional<Member> findById(int id) {
        return memberRepository.findById(id);
    }

    public String getRandomSecureTip() {
        return "비밀번호의 유효기간은 %d일 입니다.".formatted(memberPolicy.getNeedToChangePasswordDays());
    }
}