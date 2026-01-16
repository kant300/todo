package com.example.todo.Controller;

import com.example.todo.DTO.PageInfoDTO;
import com.example.todo.DTO.TodoDTO;
import com.example.todo.Service.TodoService;
import com.example.todo.Util.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class TodoController {

    // Todo 비즈니스 로직 처리 서비스
    private final TodoService todoService;

    // 페이지네이션 정보 생성 유틸 클래스
    private final PageInfo pageInfo;

    // ===================== 목록 조회 =====================
    // 페이지 정보를 전달받아 Todo 목록 조회
    // 조회된 결과로 페이지네이션 정보를 생성하여 화면에 전달
    @GetMapping({"/", "/todo/list"})
    public String listForm(
            // 페이지 정보가 없으면 기본값으로 1페이지 설정
            @PageableDefault(page = 1) Pageable pageable,
            Model model
    ) {
        // 요청된 페이지의 Todo 목록 조회
        Page<TodoDTO> list = todoService.list(pageable);

        // 조회 결과를 기반으로 페이지네이션 정보 생성
        PageInfoDTO pageInfoDTO = pageInfo.getPageInfo(list);

        // 목록 데이터와 페이지 정보 전달
        model.addAttribute("todoDTO", list);
        model.addAttribute("pageInfoDTO", pageInfoDTO);

        return "todo/list";
    }

    // ===================== 등록 화면 =====================
    @GetMapping("/todo/register")
    public String registerForm() {
        return "todo/register";
    }

    // ===================== 등록 처리 =====================
    @PostMapping("/todo/register")
    public String registerProc(TodoDTO todoDTO) {

        // Todo 등록 처리
        todoService.register(todoDTO);

        // 목록 화면으로 이동
        return "redirect:/todo/list";
    }

    // ===================== 수정 화면 =====================
    @GetMapping("/todo/modify")
    public String modifyForm(Long id, Model model) {

        // 수정할 Todo 데이터 조회
        TodoDTO todoDTO = todoService.read(id);

        // 조회된 데이터 전달
        model.addAttribute("todoDTO", todoDTO);

        return "todo/modify";
    }

    // ===================== 수정 처리 =====================
    @PostMapping("/todo/modify")
    public String modifyProc(TodoDTO todoDTO){

        // Todo 수정 처리
        todoService.modify(todoDTO);

        // 목록 화면으로 이동
        return "redirect:/todo/list";
    }

    // ===================== 삭제 처리 =====================
    @GetMapping("/todo/remove")
    public String removeProc(Long id) {

        // ID에 해당하는 Todo 삭제
        todoService.remove(id);

        // 목록 화면으로 이동
        return "redirect:/todo/list";
    }
}
