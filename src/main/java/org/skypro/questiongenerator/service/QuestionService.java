package org.skypro.questiongenerator.service;

import org.skypro.questiongenerator.model.Question;

import java.util.Collection;


public interface QuestionService {
    Question add(Question question);
    Question remove(Question question);
    Collection<Question> getAll();
    Question getRandomQuestion();
}


