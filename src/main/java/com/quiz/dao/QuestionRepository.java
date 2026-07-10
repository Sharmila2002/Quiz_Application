package com.quiz.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.quiz.entity.Questions;

@Repository
public interface QuestionRepository extends JpaRepository<Questions, Integer>{
	
	public List<Questions> findByCategory(String category);
	
}
