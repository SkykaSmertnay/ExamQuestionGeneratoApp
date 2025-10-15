package org.skypro.questiongenerator.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.skypro.questiongenerator.model.Question;

import java.util.Collection;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class JavaQuestionServiceTest {

    private JavaQuestionService service;

    @BeforeEach
    void setUp() {
        service = new JavaQuestionService();
        // очистим стартовые, чтобы тесты были детерминированны
        service.getAll().forEach(q -> service.remove(q));
    }

    @Test
    void addAndGetAll() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");

        service.add(q1);
        service.add(q2);

        Collection<Question> all = service.getAll();
        assertEquals(2, all.size());
        assertTrue(all.contains(q1));
        assertTrue(all.contains(q2));
    }

    @Test
    void duplicateAddDoesNotCreateNew() {
        Question q1 = new Question("Q1", "A1");
        service.add(q1);
        service.add(new Question("Q1", "A1"));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void removeExisting() {
        Question q = new Question("Q1", "A1");
        service.add(q);
        Question removed = service.remove(q);
        assertNotNull(removed);
        assertEquals(0, service.getAll().size());
    }

    @Test
    void getRandomQuestionReturnsOneOfExisting() {
        Question q1 = new Question("Q1", "A1");
        Question q2 = new Question("Q2", "A2");
        service.add(q1);
        service.add(q2);

        Question rand = service.getRandomQuestion();
        assertNotNull(rand);
        assertTrue(new HashSet<>(service.getAll()).contains(rand));
    }

    @Test
    void getRandomQuestionWhenEmptyReturnsNull() {
        // service initialized empty in setUp
        assertNull(service.getRandomQuestion());
    }
}
