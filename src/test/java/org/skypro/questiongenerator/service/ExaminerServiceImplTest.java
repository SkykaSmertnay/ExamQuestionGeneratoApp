package org.skypro.questiongenerator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.questiongenerator.model.Question;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExaminerServiceImplTest {

    private JavaQuestionService questionService;
    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
        questionService.getAll().forEach(q -> questionService.remove(q));
        questionService.add(new Question("Q1","A1"));
        questionService.add(new Question("Q2","A2"));
        questionService.add(new Question("Q3","A3"));
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void getQuestionsReturnsRequestedAmountUnique() {
        List<Question> qs = examinerService.getQuestions(2);
        assertEquals(2, qs.size());
        assertNotEquals(qs.get(0), qs.get(1));
    }

    @Test
    void getQuestionsThrowsWhenAmountGreaterThanAvailable() {
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(10));
    }

    @Test
    void getQuestionsZeroReturnsEmptyList() {
        List<Question> qs = examinerService.getQuestions(0);
        assertTrue(qs.isEmpty());
    }
}
