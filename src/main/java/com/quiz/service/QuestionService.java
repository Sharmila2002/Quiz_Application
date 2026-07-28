package com.quiz.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.quiz.dao.QuestionRepository;
import com.quiz.entity.Questions;

@Service
public class QuestionService {
	
	@Autowired
	protected QuestionRepository questionRepo;
	
	public ResponseEntity<List<Questions>> getAllQuestions()
	{
		try
		{
		return new ResponseEntity<>(questionRepo.findAll(),HttpStatus.OK);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<List<Questions>> getQuestionByCategory(String category) {
		try
		{
		return new ResponseEntity<>(questionRepo.findByCategory(category),HttpStatus.OK);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(),HttpStatus.BAD_REQUEST);
	}

	//add question
	public ResponseEntity<String> addQuestions(Questions question) {
		questionRepo.save(question);
		return new ResponseEntity<String>("success",HttpStatus.CREATED);
	}
	
	public void deleteQuestionsById(Integer id) {
		 questionRepo.deleteById(id);
	}
	 

}
