package com.java.springboot.delivery.food_delivery.Sample.repository;

import com.java.springboot.delivery.food_delivery.Sample.model.Todo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TodoRepository extends JpaRepository<Todo, Long>
{

}
