package com.java.springboot.delivery.food_delivery.Sample.controller;


import com.java.springboot.delivery.food_delivery.Sample.dto.TodoRequest;
import com.java.springboot.delivery.food_delivery.Sample.dto.TodoResponse;
import com.java.springboot.delivery.food_delivery.Sample.service.TodoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
public class TodoRestController
{
    @Autowired
    private TodoService todoService;

    @PostMapping("v1/todo")
    public ResponseEntity<Object> createTodo(@RequestBody TodoRequest todoRequest){
        log.info("Creating todo request: {}", todoRequest);
        todoService.create(todoRequest);

        return ResponseEntity.ok().build();
    }

    @PostMapping("av1/todo")
    public void createTodoa(@RequestBody TodoRequest todoRequest){
        log.info("Creating todo request: {}", todoRequest);
        todoService.create(todoRequest);

    }

    @PutMapping("v1/todo/{id}")
    public ResponseEntity<Object> updateTodo(@RequestBody TodoRequest todoRequest,
                                             @PathVariable String id){
        log.info("Updating todo with id {} request: {} ", id, todoRequest);
        todoService.update(Long.parseLong(id), todoRequest);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("v1/todo/{id}")
    public ResponseEntity<?> deleteTodo(@PathVariable String id){
        log.info("Deleting todo with id {}", id);
        todoService.delete(Long.parseLong(id));

        return ResponseEntity.accepted().build();
    }

    @GetMapping("v1/todo")
    public ResponseEntity<List<TodoResponse>> getAll(){
        log.info("Getting all todos");
        List<TodoResponse> todoResponses = todoService.getAll();
        return ResponseEntity.ok(todoResponses);
    }


    @GetMapping("v1/todo/{id}")
    public ResponseEntity<TodoResponse> getTodo(@PathVariable String id){
        log.info("Getting todo with id {}", id);
        TodoResponse todoResponse = todoService.getById(Long.parseLong(id));
        if (todoResponse.getId() == null){ // or a better null/empty check
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok().body(todoResponse);
    }


//    @GetMapping
//    public String hello(){
//        log.info("hello from rest controller");
//        return "hello world!!";
//    }
}
