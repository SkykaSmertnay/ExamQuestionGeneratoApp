package org.skypro.questiongenerator.service;

import org.skypro.questiongenerator.model.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service("javaQuestionService")
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions = new LinkedHashSet<>();
    private final Random random = new Random();

    public JavaQuestionService() {
        add(new Question("Что такое JVM?", "Java Virtual Machine"));
        add(new Question("Что такое JDK?", "Java Development Kit"));
        add(new Question("Что такое JRE?", "Java Runtime Environment"));
        add(new Question("Что такое примитивы?", " Примитивы - это базовые типы данных, которые дают возможность хранить и манипулировать простыми значениями"));
        add(new Question("На какие 4 группы делятся примитивы?", "Целочисленные типы, тип с плавающей точкой, символьный тип, логический тип "));
    }

    @Override
    public  Question add(Question question) {
        if (questions.contains(question)) {
            return questions.stream().filter(q -> q.equals(question)).findFirst().orElse(question);
        }
        questions.add(question);
        return question;
    }

    @Override
    public  Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        } else {
            return null;
        }
    }

    @Override
    public  Collection<Question> getAll() {
        return Collections.unmodifiableList(new ArrayList<>(questions));
    }

    @Override
    public Question getRandomQuestion() {
        int size = questions.size();
        if (size == 0) {
            return null;
        }
        int index = random.nextInt(size);
        Iterator<Question> it = questions.iterator();
        for (int i = 0; i < index; i++) {
            it.next();
        }
        return it.next();
    }
}
