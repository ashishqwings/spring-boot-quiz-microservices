package com.hcl.QuizService.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.QuizService.entities.Quiz;
import com.hcl.QuizService.services.QuizService;

@RestController
@RequestMapping("/quiz")
public class QuizController {
	
	private QuizService quizService;
	
	public QuizController(QuizService quizService) {
		this.quizService = quizService;
	}
	
	//create : gets a Quiz object in the request body
	
	@PostMapping
	public Quiz create(@RequestBody Quiz quiz) {
		
		System.out.println("TITLE = " + quiz.getTitle());
		return quizService.add(quiz);
	}
	
	
	//get all quizzes
	
	@GetMapping
	public List<Quiz> get() {
		return quizService.get();
	}
	
	
	//get one quiz
	@GetMapping("/{id}")
	public Quiz getOne(@PathVariable Long id) {
		return quizService.get(id);
	}
	
	

}
