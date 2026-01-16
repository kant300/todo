package com.example.todo.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "todo")//Entity마다 중복없이 사용
@Setter @Getter
@AllArgsConstructor@NoArgsConstructor
@ToString @Builder
public class TodoEntity extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //길이는 100자까지, 생략은 불가능
    @Column(name = "title", length = 100, nullable = false)
    private String title;
    @Column(name = "content", length = 200)
    private String content;
    @Column(name = "level")
    private Integer level;
}

