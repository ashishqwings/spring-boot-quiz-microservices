package com.hcl.question.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.question.entities.Question;
import com.hcl.question.services.QuestionService;

@RestController
@RequestMapping("/question")
public class QuestionController {

	private QuestionService questionService;

	public QuestionController(QuestionService questionService) {
		this.questionService = questionService;
	}


	//create
	@PostMapping
	public Question create(@RequestBody Question question) {

		return questionService.create(question);
	}


	//getall

	@GetMapping
	public List<Question> getAll() {
		return questionService.get();
	}

	// get one
	@GetMapping("/{id}")
	public Question get(@PathVariable Long id) {
		return questionService.getOne(id);
	}

	//get questions of a particular quiz

	@GetMapping("/quiz/{id}")
	public List<Question> getQuestionsOfQuiz(@PathVariable Long id) {
		return questionService.getQuestionsOfQuiz(id);
	}

}
