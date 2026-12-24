package com.back.shared.member.dto;

import com.back.boundedContext.cash.domain.CashMember;
import com.back.boundedContext.market.domain.MarketMember;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.domain.PostMember;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class MemberDto {
    private int id;
    private String username;
    private String nickname;
    private int activityScore;
    private LocalDateTime createDate;
    private LocalDateTime modifyDate;

    private MemberDto(int id, String username, String nickname, int activityScore, LocalDateTime createDate, LocalDateTime modifyDate) {
        this.id = id;
        this.username = username;
        this.nickname = nickname;
        this.activityScore = activityScore;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
    }

    public static MemberDto of(Member member) {
        return new MemberDto(
                member.getId(),
                member.getUsername(),
                member.getNickname(),
                member.getActivityScore(),
                member.getCreateDate(),
                member.getModifyDate()
        );
    }

    public PostMember toPostMember() {
        return new PostMember(
                this.getId(),
                this.getUsername(),
                "",
                this.getNickname(),
                this.getActivityScore(),
                this.getCreateDate(),
                this.getModifyDate()
        );
    }

    public CashMember toCashMember() {
        return new CashMember(
                this.getId(),
                this.getUsername(),
                "",
                this.getNickname(),
                this.getActivityScore(),
                this.getCreateDate(),
                this.getModifyDate()
        );
    }

    public MarketMember toMarketMember() {
        return new MarketMember(
                this.getId(),
                this.getUsername(),
                "",
                this.getNickname(),
                this.getActivityScore(),
                this.getCreateDate(),
                this.getModifyDate()
        );
    }
}
