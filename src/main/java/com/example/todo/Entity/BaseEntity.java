package com.example.todo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

//각 테이블의 공통으로 사용하는 필드를 만들어서 적용
@Getter
@Setter
@MappedSuperclass//다른 테이블에 적용할 클래스
@EntityListeners(AuditingEntityListener.class)//날짜자동생성
//클래스를 독립적으로 사용 불가능 다른 클래스에 상속해서만 사용(abstract)
public abstract class BaseEntity {
    //생성날짜는 생략불가능, 수정도 불가능
    @Column(name="regDate", nullable = false, updatable = false)
    @CreatedDate//저장시 적용
    private LocalDateTime regDate;//생성날짜(등록)
    @Column(name="modDate")
    @LastModifiedDate//마지막수정시적용
    private LocalDateTime modDate;//수정날짜(등록,수정)

}
