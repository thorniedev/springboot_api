package com.java.springboot.delivery.food_delivery.Sample.service;


import com.java.springboot.delivery.food_delivery.Sample.dto.TodoRequest;
import com.java.springboot.delivery.food_delivery.Sample.dto.TodoResponse;

import java.util.List;

public interface TodoService
{
    void create(TodoRequest todoRequest);
    void update(Long id,TodoRequest todoRequest);
    void delete(Long id);

    TodoResponse getById(Long id);
    List<TodoResponse> getAll();

}
