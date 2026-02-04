package com.exam.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.exam.todo.entity.Todo;
import com.exam.todo.service.TodoService;

@Controller
public class TodoController {

    private final TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // List page
    @GetMapping("/")
    public String viewTodos(Model model) {
        model.addAttribute("todos", service.getAllTodos());
        return "todo-list";
    }

    // Add page
    @GetMapping("/add")
    public String addTodoForm(Model model) {
        model.addAttribute("todo", new Todo());
        return "add-todo";
    }

    // Save todo (UPDATED)
    @PostMapping("/save")
    public String saveTodo(@ModelAttribute Todo todo) {
        // status will come from UI dropdown now
        service.saveTodo(todo);
        return "redirect:/";
    }

    // Mark complete (safe version)
    @GetMapping("/complete/{id}")
    public String markComplete(@PathVariable Long id) {
        Todo todo = service.getTodoById(id);
        if (todo != null) {
            todo.setStatus("Complete");
            service.saveTodo(todo);
        }
        return "redirect:/";
    }

    // Delete
    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        service.deleteTodo(id);
        return "redirect:/";
    }
}
