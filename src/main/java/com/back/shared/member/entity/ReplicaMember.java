package com.back.shared.member.entity;

import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
public abstract class ReplicaMember extends BaseMember {

    @Id
    protected int id;

    protected LocalDateTime createDate;
    protected LocalDateTime modifyDate;
}
