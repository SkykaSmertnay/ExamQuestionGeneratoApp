package org.skypro.questiongenerator.service;

import org.skypro.questiongenerator.model.Question;

import java.util.List;

public interface ExaminerService {
    List<Question> getQuestions(int amount);
}
