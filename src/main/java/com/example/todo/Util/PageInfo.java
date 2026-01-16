package com.example.todo.Util;

import com.example.todo.DTO.PageInfoDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/*
 * 페이지처리를 위한 로직
 * 여러 프로젝트에서 반복적으로 사용할 로직
 */
@Component
public class PageInfo {
    /*
     * 객첼르 받아서 페이지 정보를 만들어서 PageInfoDTO에 전달
     */
    public PageInfoDTO getPageInfo(Page<?> page){
        //전체 페이지 수
        int totalPages = page.getTotalPages();

        if(totalPages == 0 ){//페이지 내용이 1페이지밖에 안되면
            return  new PageInfoDTO(0,0,0,0,0,0,0);
        }
        //데이터베이스의 페이지번호 +1 => HTML출력할 페이지번호
        int current = page.getNumber() + 1;
        //페이지번호의 출력 갯수(이전 1,2,3,4,5,6,7,8,9,10 다음)
        int blockLimit = 10;
        //중간위치값(현재페이지 번호)
        int halfBlock = blockLimit / 2;

        //시작페이지번호와 마지막페이지 번호
        int start = Math.max(1, current - halfBlock);// 이중 큰값을 저장
        int end = start+blockLimit+1;//

        if(end>totalPages){
            end = totalPages;
            start = Math.min(1, end-blockLimit+1);
        }

        //이전, 다음, 마지막
        //+-에서 1이면 한페이지 이동, blockLimit이면 그룹으로 이동
        int prev = Math.max(1, current-blockLimit);
        int next = Math.min(totalPages, current+blockLimit);
        int last = totalPages;

        //전체레코드수
        long totalRecords = page.getTotalElements();

        return new PageInfoDTO(start,end,prev,current,next,last,totalRecords);
    }
}
