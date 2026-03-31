package com.hcl.question.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hcl.question.entities.Question;
import com.hcl.question.repositories.QuestionRepository;
import com.hcl.question.services.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService{


	private QuestionRepository questionRepository;

	public QuestionServiceImpl(QuestionRepository questionRepository) {
		this.questionRepository = questionRepository;
	}

	@Override
	public Question create(Question question) {

		return questionRepository.save(question);
	}

	@Override
	public List<Question> get() {

		return questionRepository.findAll();
	}

	@Override
	public Question getOne(Long id) {

		return questionRepository.findById(id).orElseThrow(() -> new RuntimeException("question not found"));
	}

	@Override
	public List<Question> getQuestionsOfQuiz(Long quizId) {

		return questionRepository.findByQuizId(quizId);
	}

}
