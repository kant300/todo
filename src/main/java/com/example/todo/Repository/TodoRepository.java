package com.example.todo.Repository;

import com.example.todo.Entity.TodoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository
        extends JpaRepository<TodoEntity, Long> {
    //JPA : 조회(일반,페이지), 저장, 삭제는 기본기능
    //JPA에 검색기능은 나중에 구현
    //저장 : save(entity)
    //삭제 : deleteALL() 모두, deleteBy변수명() 해당데이터삭제
    //조회 : findAll() 모두, findBy변수명() 해당데이터조회
    //By에 변수명, 관계연산자, 논리연산자로 구성해서 작성
}
