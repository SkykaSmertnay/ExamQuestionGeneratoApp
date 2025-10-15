package org.skypro.questiongenerator.controller;

import org.skypro.questiongenerator.model.Question;
import org.skypro.questiongenerator.service.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final QuestionService questionService;

    public JavaQuestionController(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }


    @GetMapping("/add")
    public ResponseEntity<Question> add(@RequestParam String question, @RequestParam String answer) {
        Question q = new Question(question, answer);
        Question added = questionService.add(q);
        return ResponseEntity.ok(added);
    }

    @GetMapping("/remove")
    public ResponseEntity<Question> remove(@RequestParam String question, @RequestParam String answer) {
        Question q = new Question(question, answer);
        Question removed = questionService.remove(q);
        if (removed == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(removed);
    }

    @GetMapping
    public ResponseEntity<Collection<Question>> getAll() {
        return ResponseEntity.ok(questionService.getAll());
    }
}
