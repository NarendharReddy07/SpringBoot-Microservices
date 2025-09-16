package com.narendhar.QuizApplication.Service;

import com.narendhar.QuizApplication.DTO.AddQuestionRequest;
import com.narendhar.QuizApplication.Model.Question;
import com.narendhar.QuizApplication.Repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NO_CONTENT);
        }
    }

    public ResponseEntity<List<Question>> findByCategory(String category) {
        try {
            return new ResponseEntity<>(questionRepo.findAllByCategory(category),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.NO_CONTENT);
        }
    }


    public String addQuestion(AddQuestionRequest request) {


        Question question=new Question();

        question.setCategory(request.getCategory());
        question.setQuestion_title(request.getQuestion_title());
        question.setDifficulty_level(request.getDifficulty_level());
        question.setOption1(request.getOption1());
        question.setOption2(request.getOption2());
        question.setOption3(request.getOption3());
        question.setOption4(request.getOption4());
        question.setRight_answer(request.getRight_answer());

        questionRepo.save(question);
        return "success";
    }
}
