package com.example.todo.Util;

import com.example.todo.DTO.PageInfoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

/*
 * 페이지 처리를 위한 공통 로직 클래스
 * 여러 프로젝트에서 재사용 가능
 */
@Component
public class PageInfo {
    // 화면에 표시할 페이지 번호 개수
    // 예: [이전] 1 2 3 [다음]
    @Value("${paging.pageNumber-limit}")
    int blockLimit = 2;

    /*
     * Page 객체를 전달받아
     * 화면에서 사용할 페이지 정보(PageInfoDTO)를 생성
     */
    public PageInfoDTO getPageInfo(Page<?> page){
        // 전체 페이지 수 (예: 총 데이터 53개, size 10 → 6페이지)
        int totalPages = page.getTotalPages();

        // 전체 레코드 수 (DB 데이터 총 개수)
        long totalRecords = page.getTotalElements();

        // 페이지가 하나도 없을 경우 (데이터 없음)
        if(totalPages == 0) {
            return new PageInfoDTO(0, 0, 0, 0, 0, 0, 0);
        }

        // 현재 페이지 번호
        // Page 객체는 0부터 시작 → 화면 출력용은 +1
        int current = page.getNumber() + 1;

        // 현재 페이지를 중앙에 배치하기 위한 기준 값
        // blockLimit=3 → halfBlock=1
        int halfBlock = blockLimit / 2;

        // 시작 페이지 번호 계산
        // current - halfBlock 이 1보다 작으면 1로 보정
        int start = Math.max(1, current - halfBlock);

        // 끝 페이지 번호 계산
        // 시작 페이지 + 출력할 개수 - 1
        int end = start + blockLimit - 1;

        // 끝 페이지가 전체 페이지 수를 초과할 경우 보정
        if(end > totalPages){
            end = totalPages;
            // 끝 페이지 기준으로 다시 시작 페이지 계산
            start = Math.max(1, end - blockLimit + 1);
        }

        // 이전 페이지(블록 이동)
        // current - blockLimit → 이전 그룹의 시작 페이지
        int prev = Math.max(1, current - blockLimit);

        // 다음 페이지(블록 이동)
        // current + blockLimit → 다음 그룹의 시작 페이지
        int next = Math.min(totalPages, current + blockLimit);

        // 마지막 페이지 번호
        int last = totalPages;

        // 계산된 값을 PageInfoDTO에 담아서 반환
        return new PageInfoDTO(
                start,        // 시작 페이지 번호
                end,          // 끝 페이지 번호
                prev,         // 이전 페이지(블록)
                current,      // 현재 페이지
                next,         // 다음 페이지(블록)
                last,         // 마지막 페이지
                totalRecords  // 전체 데이터 개수
        );
    }
}
