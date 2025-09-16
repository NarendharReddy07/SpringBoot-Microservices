package com.narendhar.QuizApplication.Repository;

import com.narendhar.QuizApplication.Model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo  extends JpaRepository<Question, Integer>{

    public List<Question> findAllByCategory(String category);

    //Native query to find questions by category
    @Query(value = "SELECT * FROM question WHERE category = :category ORDER BY RANDOM() LIMIT :nQues", nativeQuery = true)
    public  List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("nQues") Integer noOfQuestions);

}
