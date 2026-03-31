package com.hcl.QuizService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcl.QuizService.entities.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long>{

}
