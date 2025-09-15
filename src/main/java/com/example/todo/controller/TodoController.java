package com.example.todo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.todo.dao.TodoDao;

@Controller
public class TodoController {
	private final TodoDao todoDao;
	
	public TodoController(TodoDao todoDao) {
		this.todoDao = todoDao;
	}
	
	@GetMapping
}
