package com.exam.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exam.todo.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    
}
