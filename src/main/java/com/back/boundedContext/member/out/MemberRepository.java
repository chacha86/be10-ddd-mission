package com.back.boundedContext.member.out;

import com.back.boundedContext.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

//out : 사실 repository를 바로 여기 두는 건 별로고
// out에는 interface만 둔다.
public interface MemberRepository extends JpaRepository<Member, Integer> {
    Optional<Member> findByUsername(String username);
}