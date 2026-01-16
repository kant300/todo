package com.example.todo.Service;

import com.example.todo.DTO.TodoDTO;
import com.example.todo.Entity.TodoEntity;
import com.example.todo.Repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoService {
    @Value("${paging.pageItem-limit}")
    int pageLimit = 2;

    private final TodoRepository todoRepository;
    private final ModelMapper modelMapper;

    //1.목록(조회할 페이지번호를 받아서 해당 페이지의 레코드를 조회해서 레코드와 페이지정보를 전달)
    public Page<TodoDTO> list(Pageable page) {

        // 화면에서 전달받은 페이지 번호를 DB 기준(0부터 시작)으로 변환
        int currentPage = page.getPageNumber() - 1;

        // 페이지 요청 정보 생성
        // currentPage : 조회할 페이지 번호 (0부터 시작)
        // pageLimit   : 한 페이지에 조회할 데이터 개수
        // 정렬 기준    : id 기준 내림차순 (최신 데이터 우선)
        Pageable pageable = PageRequest.of(
                currentPage,
                pageLimit,
                Sort.by(Sort.Direction.DESC, "id")
        );

        // 페이징 조건에 맞는 TodoEntity 목록 조회
        Page<TodoEntity> todoEntity = todoRepository.findAll(pageable);

        // Entity → DTO 변환 (Page 객체 형태 유지)
        Page<TodoDTO> todoDTOS = todoEntity.map(
                data -> modelMapper.map(data, TodoDTO.class)
        );

        // 변환된 DTO 페이지 반환
        return todoDTOS;
    }

    // 단건 조회 : ID로 Todo 조회 후 DTO로 변환하여 반환
    public TodoDTO read(Long id) {

        // ID에 해당하는 TodoEntity 조회
        Optional<TodoEntity> todoEntity = todoRepository.findById(id);

        // 조회된 Entity를 DTO로 변환
        TodoDTO todoDTO = modelMapper.map(todoEntity, TodoDTO.class);

        // 변환된 DTO 반환
        return todoDTO;
    }

    // 등록 : 전달받은 DTO를 Entity로 변환하여 저장
    public void register(TodoDTO todoDTO) {

        // DTO → Entity 변환
        TodoEntity todoEntity = modelMapper.map(todoDTO, TodoEntity.class);

        // Entity 저장
        todoRepository.save(todoEntity);
    }

    // 수정 : ID에 해당하는 데이터가 존재하면 수정 내용 저장
    public void modify(TodoDTO todoDTO) {

        // 수정 대상 Entity 조회
        Optional<TodoEntity> read = todoRepository.findById(todoDTO.getId());

        // 조회 결과가 존재할 경우에만 수정 처리
        if (read.isPresent()) {

            // 수정된 DTO를 Entity로 변환
            TodoEntity todoEntity = modelMapper.map(todoDTO, TodoEntity.class);

            // 변경 내용 저장
            todoRepository.save(todoEntity);
        }
    }

    // 삭제 : ID에 해당하는 Todo 데이터 삭제
    public void remove(Long id) {

        // ID 기준 데이터 삭제
        todoRepository.deleteById(id);
    }
}
