package com.exam.todo.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.exam.todo.entity.Todo;
import com.exam.todo.repository.TodoRepository;



@Service
public class TodoService {
        private final TodoRepository repo;

    public TodoService(TodoRepository repo) {
        this.repo = repo;
    }

    public List<Todo> getAllTodos() {
        return repo.findAll();
    }

    public void saveTodo(Todo todo) {
        repo.save(todo);
    }

    public Todo getTodoById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteTodo(Long id) {
        repo.deleteById(id);
    }
    
}
