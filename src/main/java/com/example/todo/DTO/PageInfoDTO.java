package com.example.todo.DTO;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@ToString @Builder
public class PageInfoDTO {
    private int start;      //시작 페이지번호
    private int end;        //끝 페이지번호
    private int prev;       //이전 페이지번호
    private int current;    //현재 페이지번호
    private int next;       //다음 페이지번호
    private int last;       //마지막 페이지번호
    private long totalRecords; //전체레코드(데이터) 수
}
