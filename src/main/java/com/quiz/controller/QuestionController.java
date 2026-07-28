package com.quiz.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.quiz.entity.Questions;
import com.quiz.service.QuestionService;


@RestController
public class QuestionController {
	
	@Autowired
	QuestionService questionService;
	
	@GetMapping("/all_questions")
	public ResponseEntity<List<Questions>> getAllQuestions()
	{
		return questionService.getAllQuestions();
	}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<Questions>> getQuestionByCateory(@PathVariable String category)
	{
		return questionService.getQuestionByCategory(category);
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addQuestions(@RequestBody Questions question)
	{
		return questionService.addQuestions(question);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteQuestions(@PathVariable Integer id)
	{
		 questionService.deleteQuestionsById(id);
	}
	

}
