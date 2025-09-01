package com.subbu.questionmicro.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.subbu.questionmicro.entity.Question;
import com.subbu.questionmicro.entity.QuestionWrapper;
import com.subbu.questionmicro.entity.Response;
import com.subbu.questionmicro.service.QuestionService;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionservice;

    @GetMapping("allquestions")
    public ResponseEntity<List<Question>> getAllquestions() {
        try {
            return new ResponseEntity<>(questionservice.getAllQuestions(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getCategoryquestions(@PathVariable("category") String category) {
        try {
            return new ResponseEntity<>(questionservice.getQuestionbyDifficulty(category), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("addQuestion")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        try {
            String result = questionservice.addQuestion(question);
            return new ResponseEntity<>(result, HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to add question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("deleteQuestion/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable("id") int id) {
        try {
            String result = questionservice.deleteQuestion(id);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to delete question", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionsforQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions) {
    	return questionservice.getQuestionsForQuiz(categoryName,numQuestions );
    }
    
    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionfromId(@RequestBody List<Integer> questionIds){
    	
 
    	return questionservice.getQuestionsFromId(questionIds);
}
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> response){
    	return questionservice.getScore(response);
    }
}
