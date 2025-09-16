package com.narendhar.QuizApplication.Service;

import com.narendhar.QuizApplication.DTO.QuizResponse;
import com.narendhar.QuizApplication.Model.Question;
import com.narendhar.QuizApplication.Model.QuestionWrapper;
import com.narendhar.QuizApplication.Model.Quiz;
import com.narendhar.QuizApplication.Repository.QuestionRepo;
import com.narendhar.QuizApplication.Repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(String category, Integer numberOfQuestions, String title) {
        try{


            List<Question> questionsList=questionRepo.findRandomQuestionsByCategory(category,numberOfQuestions);

            if(questionsList.isEmpty())
                return new ResponseEntity<>("Not enough questions available for the given category", HttpStatus.BAD_REQUEST);
            Quiz quiz=new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questionsList);
            quizRepo.save(quiz);
            return new ResponseEntity<>("Quiz created successfully with title "+title, HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>("Error occured while creating quiz with title " + title, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }



    public ResponseEntity<String> calculateResult(Integer quizId, List<QuizResponse> responseList) {
        try{

            Quiz quiz=quizRepo.findById(quizId).get();
            List<Question> questionsFromDb= quiz.getQuestions();
            int i=0,rightCount=0;
            for(QuizResponse response:responseList){
                if(questionsFromDb.get(i).getRight_answer().equals(response.getRight_answer()))
                    rightCount++;
                i++;
            }
            return new ResponseEntity<>("Number of questions answered correct are "+rightCount,HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>("error while calucating result",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<Quiz>> getAllQuiz() {
       return new ResponseEntity<>(quizRepo.findAll(),HttpStatus.OK);
    }

    public List<QuestionWrapper> getAllQuizQuestions(Integer quizId) {
        //try {
            List<Question> questions = quizRepo.findById(quizId).get().getQuestions();

            List<QuestionWrapper> questionWrapperList = new ArrayList<>();
            for (Question question : questions) {

                QuestionWrapper questionWrapper = new QuestionWrapper();

                questionWrapper.setQuestion_title(question.getQuestion_title());
                questionWrapper.setOption1(question.getOption1());
                questionWrapper.setOption2(question.getOption2());
                questionWrapper.setOption3(question.getOption3());
                questionWrapper.setOption4(question.getOption4());

                questionWrapperList.add(questionWrapper);

            }
            return questionWrapperList;
            //return new ResponseEntity(questionWrapperList, HttpStatus.OK);
        //}catch (Exception e){
            //throw  new Exception("unable to fetch questions",HttpStatus.INTERNAL_SERVER_ERROR);

    }
}
