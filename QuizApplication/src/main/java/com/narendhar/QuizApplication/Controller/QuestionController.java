package com.narendhar.QuizApplication.Controller;

import com.narendhar.QuizApplication.DTO.AddQuestionRequest;
import com.narendhar.QuizApplication.Model.Question;
import com.narendhar.QuizApplication.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{categoryType}")
    public ResponseEntity<List<Question>> getQuestionsByCategory(@PathVariable String categoryType){
        return questionService.findByCategory(categoryType);
    }

    @PostMapping("/add")
    public String addQuestion(@RequestBody AddQuestionRequest request){
        return questionService.addQuestion(request);
    }


}



