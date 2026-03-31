package com.hcl.QuizService.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.hcl.QuizService.entities.Quiz;
import com.hcl.QuizService.repository.QuizRepository;
import com.hcl.QuizService.services.QuestionClient;
import com.hcl.QuizService.services.QuizService;


@Service
public class QuizServiceImpl implements QuizService {
	
	private QuizRepository quizRepository;
	
	private QuestionClient questionClient;
	
	
	//constructor injection
	public QuizServiceImpl(QuizRepository quizRepository, QuestionClient questionClient) {
		this.quizRepository = quizRepository;
		this.questionClient = questionClient;
	}

	@Override
	public Quiz add(Quiz quiz) {
		
		return quizRepository.save(quiz);
		
	}

	@Override
	public List<Quiz> get() {
		
		List<Quiz> quizzes = quizRepository.findAll();
		
		List<Quiz> newQuizList =  quizzes.stream().map(quiz -> {
			quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getId()));
			return quiz;
		}).collect(Collectors.toList());
		
		return quizRepository.findAll();
	}

	@Override
	public Quiz get(Long quizId) {
		
		Quiz quiz =  quizRepository.findById(quizId).orElseThrow(() -> new RuntimeException("quiz not found"));
		
		quiz.setQuestions(questionClient.getQuestionsOfQuiz(quiz.getId()));
		
		return quiz;
		
	}


}
