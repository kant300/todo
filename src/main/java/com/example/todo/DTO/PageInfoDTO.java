package com.example.todo.DTO;

import lombok.*;

@Getter@Setter
@AllArgsConstructor@NoArgsConstructor
@ToString@Builder
public class PageInfoDTO {
    private int start;      //시작페이지번호
    private int end;        //끝페이지번호
    private int prev;       //이전페이지번호
    private int current;    //현재페이지번호
    private int next;       //다음페이지번호
    private int last;       //마지막페이지번호
    private long totalRecords; //전체레코드(데이터)수
}
