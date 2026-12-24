package com.back.global.entity;

import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class) //자동 주입
@NoArgsConstructor
@Getter

//id는 wallet id 직접 지정. 날짜는 자동 기록
//wallet 위한 클래스
public abstract class BaseManualIdAndAutoTime extends BaseEntity{

    @Id
    private int id;
    @CreatedDate
    private LocalDateTime createDate;
    @LastModifiedDate
    private LocalDateTime modifyDate;

    public BaseManualIdAndAutoTime(int id) {
        this.id = id;
    }

}
