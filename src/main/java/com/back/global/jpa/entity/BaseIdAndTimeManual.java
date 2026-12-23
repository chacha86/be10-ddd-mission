package com.back.global.jpa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import java.time.LocalDateTime;


@MappedSuperclass
@Getter
public abstract class BaseIdAndTimeManual extends BaseEntity {
    @Id
    private int id;

    private LocalDateTime createDate;

    private LocalDateTime modifyDate;
}