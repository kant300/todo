package com.example.todo.Service;

import com.example.todo.DTO.TodoDTO;
import com.example.todo.Entity.TodoEntity;
import com.example.todo.Repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor//자동주입
public class TodoService {
    //사용할 Repository, ModelMapper를 생성
    //            사용할 클래스    프로그램에서 접근
    private final TodoRepository todoRepository;
    private final ModelMapper modelMapper;
    //Service에서는 기본 5가지 반드시 구현
    //모든 데이터 조회 : List<>, 페이지가 있는 조회 : Page<>
    //1. 목록(조회할 페이지번호를 받아서 해당 페이지의 레코드를 조회해서 레크드와 페이지정보를 전달)
    public Page<TodoDTO> list(Pageable page) {
        int currentPage = page.getPageNumber()-1;//HTML페이지번호를 데이터베이스 페이지번호로 바꾼다.
        int pageLimit = 5;//페이지를 나눌 항목의 갯수
        //PageRequest(데이터베이스 페이스 요청)
        //currentPage(현재페이지), pageLimit(읽어올 레코드 수)
        //Sort.by(페이지를 만들때 정렬)-id로 ASC(오름차순)-저장순, DESC(내림차순)-최근순
        Pageable pageable = PageRequest.of(currentPage, pageLimit,
                Sort.by(Sort.Direction.DESC, "id"));

        Page<TodoEntity> todoEntity = todoRepository.findAll(pageable);
        //List<> : Arrays,asList(entity, DTO[].class)
        //Entity를 data에 한나씩 읽어서, data를 TodoDTO로 변환해서 todoDTO에 저장
        Page<TodoDTO> todoDTOS = todoEntity.map(
                data->modelMapper.map(data,TodoDTO.class));

        return todoDTOS;

    }


    //2. 개별조회(상세보기,수정) : 조회할 번호를 받아서 조회된 Entity를 DTO로 전달
    public TodoDTO read(Long id){
        //해당번호의 레코드를 조회
        Optional<TodoEntity> todoEntity = todoRepository.findById(id);

        //조회한 Entity를 전달할 DTO로 변환
        TodoDTO todoDTO = modelMapper.map(todoEntity, TodoDTO.class);
        return todoDTO;
    }


    //3. 등록(저장할 DTO를 받아서 저장)
    public void register(TodoDTO todoDTO){
        //입력받은 DTO->저장할 Entity변환
        TodoEntity todoEntity = modelMapper.map(
                todoDTO, TodoEntity.class
        );
        todoRepository.save(todoEntity);//저장할 Entity가 필욧
    }

    //4. 수정(수정된 DTO를 받아서 데이터베이스에 해당 데이터가 존재하면
    //수정된 DTO를 Entity로 변환해서 저장)
    public void modify(TodoDTO todoDTO){
        Optional<TodoEntity> read = todoRepository.findById(todoDTO.getId());
        if(read.isPresent()){//불러온 데이터가 있으면
            TodoEntity todoEntity = modelMapper.map(todoDTO, TodoEntity.class);
            //저장을 위해 DTO를 Entity로 변환
            todoRepository.save(todoEntity);
        }
    }


    //5. 삭제(삭제할 번호(@Id)를 받아서 해당 번호의 레코드를 삭제)
    public void remove(Long id){
        todoRepository.deleteById(id);
    }
}
