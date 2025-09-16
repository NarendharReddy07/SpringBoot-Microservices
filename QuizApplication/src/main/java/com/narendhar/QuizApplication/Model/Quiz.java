package com.narendhar.QuizApplication.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "quiz")
    @SequenceGenerator(name = "quiz", sequenceName="quiz_sequence", allocationSize = 1,initialValue = 1)
    private Integer id;
    private String title;

    @ManyToMany
    List<Question> questions;
}
