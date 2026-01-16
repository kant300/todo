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
    private final TodoService todoService;
    private final PageInfo pageInfo;

    //1. 조회
    //HTML에서 현재 페이지 정보를 받아서 (@PageableDefault(page=1) : 페이지정보가 없으면 1페이지를 기본값으로)
    //해다 페이지의 데이터를 조회
    //조회된 데이터의 페이지정보를 만든다.
    //데이터와 페이지정볼르 list.html에 전달

    @GetMapping({"/","/todo/list"})
    public String listForm(@PageableDefault(page=1) Pageable pageable, Model model){
        Page<TodoDTO> list = todoService.list(pageable);//해당페이지의 데이터를 조회
        PageInfoDTO pageInfoDTO = pageInfo.getPageInfo(list);//조회된 정보로 페이지정보를 만든다.

        model.addAttribute("todoDTO", list);
        model.addAttribute("pageInfoDTO", pageInfoDTO);

        return "todo/list";
    }


    //2. 삽입
    @GetMapping("/todo/register")
    public String registerForm(){
        return "todo/register";
    }
    @PostMapping("/todo/register")
    public String registerProc(TodoDTO todoDTO){
        todoService.register(todoDTO);

        return "redirect:/todo/list";
    }

    //3. 수정
    @GetMapping("/todo/modify")
    public String modifyForm(Long id, Model model){
        TodoDTO todoDTO = todoService.read(id);

        model.addAttribute("todoDTO",todoDTO);

        return "todo/modify";

    }
    @PostMapping("/todo/modify")
    public String modifyProc(TodoDTO todoDTO){
        todoService.modify(todoDTO);

        return "redirect:/todo/list";
    }

    //4. 삭제
    @GetMapping("/todo/remove")
    public String removeProc(Long id){
        todoService.remove(id);
        return "redirect:/todo/list";//삭제후 목록으로 이동
    }

}

