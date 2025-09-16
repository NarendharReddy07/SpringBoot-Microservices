package com.narendhar.QuizApplication.Controller;

import com.narendhar.QuizApplication.DTO.QuizResponse;
import com.narendhar.QuizApplication.Model.QuestionWrapper;
import com.narendhar.QuizApplication.Model.Quiz;
import com.narendhar.QuizApplication.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(
            @RequestParam String category,
            @RequestParam  Integer nQues,
            @RequestParam String title
    ){
        return quizService.createQuiz( category, nQues, title);
    }

    @PostMapping("submit/{quizId}")
    public ResponseEntity<String > submitQiuz(@PathVariable Integer quizId, @RequestBody List<QuizResponse> responseList){
        return quizService.calculateResult(quizId, responseList);
    }

    @GetMapping("getAllQuizes")
    public ResponseEntity<List<Quiz>> getAllQuiz(){
        return quizService.getAllQuiz();
    }

    @GetMapping("getQuestions/{quizId}")
    public List<QuestionWrapper> getAllQuizQuestions(@PathVariable Integer quizId){
        return quizService.getAllQuizQuestions(quizId);
    }
}
