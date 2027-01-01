package org.miniproject1.App;

import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository repo;

    public QuestionService(QuestionRepository repo) {
        this.repo = repo;
    }

    public List<Question> getQuestions() {
        return repo.findAll();
    }

    public Question findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Question add(Question question) {
        return repo.save(question);
    }
    public List<Question> addQuestions(List<Question> questions) {
        return repo.saveAll(questions);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public Question updateQuestion(Long id, Question question) {
        question.setId(id);
        return repo.save(question);
    }

    public List<Question> search(
            Integer year,
            String subject,
            String chapter) {

        Question probe = new Question();

        probe.setYear(year);
        probe.setSubject(subject);
        probe.setChapter(chapter);

        Example<Question> example =
                Example.of(probe);

        return repo.findAll(example);
    }
}


//
//List<Question> findByYear(Integer year);
//
//List<Question> findBySubject(String subject);
//
//List<Question> findByTopic(String topic);
//
//List<Question> findByDifficulty(String difficulty);
//
//List<Question> findByYearAndSubject(
//        Integer year,
//        String subject
//);
//
//List<Question> findByYearAndSubjectAndTopic(
//        Integer year,
//        String subject,
//        String topic
//);