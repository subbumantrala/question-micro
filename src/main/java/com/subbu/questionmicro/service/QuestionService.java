package com.subbu.questionmicro.service;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.subbu.questionmicro.dao.QuestionRepo;
import com.subbu.questionmicro.entity.Question;
import com.subbu.questionmicro.entity.QuestionWrapper;
import com.subbu.questionmicro.entity.Response;


@Service
public class QuestionService {
	
	@Autowired
	QuestionRepo repo;
	
	public List<Question> getAllQuestions(){
		return repo.findAll();
	}

	public List<Question> getQuestionbyDifficulty(String difficulty) {
		return repo.findByDifficultylevel(difficulty);
	}

	public String addQuestion(Question question) {
		repo.save(question);
		return "Success";
		
	}

	public String  deleteQuestion(int id) {
		repo.deleteById(id);
		return "Deleted";
	}

	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
		List<Question> questions=repo.findRandomQuestionsByCategory(categoryName,numQuestions);
		List<Integer> num = new ArrayList<>();
		for (Question q : questions) {
			num.add(q.getId());
			
		}

		
		return new ResponseEntity<List<Integer>>(num, HttpStatus.OK);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
		
		List<QuestionWrapper> wrappers=new ArrayList<>();
		List<Question> questions =new ArrayList<>();
		
		for(Integer id : questionIds) {
			questions.add(repo.findById(id).get());
		}
		
		for(Question question: questions) {
			QuestionWrapper wrapper=new QuestionWrapper();
			wrapper.setId(question.getId());
			wrapper.setQuestionTitle(question.getQuestionTitle());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());
			wrappers.add(wrapper);
		}
		
		return new ResponseEntity<List<QuestionWrapper>>(wrappers, HttpStatus.OK);
	}

	public ResponseEntity<Integer> getScore(List<Response> response) {
		
	
		int right=0;
		int i=0;
		for(Response response1 : response) {
			Question question=repo.findById(response1.getId()).get();
			if(response1.getResponses().equals(question.getRightAnswer())){
				right++;
				
			
			}
			
			i++;
				
		}
		return new ResponseEntity<>(right,HttpStatus.OK);
		
	}
	
	

}
