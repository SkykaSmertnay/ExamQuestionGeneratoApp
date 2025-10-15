package org.skypro.questiongenerator.service;

import org.skypro.questiongenerator.model.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    public ExaminerServiceImpl(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public List<Question> getQuestions(int amount) {
        if (amount < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Amount must be more than 0");
        }

        List<Question> all = new ArrayList<>(questionService.getAll());
        if (amount > all.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Amount too big");
        }

        List<Question> result = new ArrayList<>(amount);
        Random rnd = new Random();
        Set<Integer> chosenIndexes = new HashSet<>();
        while (result.size() < amount) {
            int idx = rnd.nextInt(all.size());
            if (chosenIndexes.add(idx)) {
                result.add(all.get(idx));
            }
        }
        return result;
    }
}
