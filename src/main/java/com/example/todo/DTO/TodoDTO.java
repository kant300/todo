package com.example.todo.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter@Setter
@AllArgsConstructor@NoArgsConstructor
@ToString@Builder
public class TodoDTO {
    private Long                 id;    //번호
    private String            title;    //제목
    private String          content;    //내용
    private Integer           level;    //중요도
    private LocalDateTime   regDate;    //생성날짜
    private LocalDateTime   modDate;    //수정날짜
}
//HTML에 필요한 변수만 선언(부족, 남아도 상관없음)
