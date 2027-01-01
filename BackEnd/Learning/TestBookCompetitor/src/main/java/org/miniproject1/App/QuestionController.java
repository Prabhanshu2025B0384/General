package org.miniproject1.App;
import java.util.*;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/questions")
@RestController
public class QuestionController {

    private final QuestionService service;

    public QuestionController(QuestionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Question> getQuestions() {
        return service.getQuestions();
    }

    @GetMapping("/{id}")
    public Question getQuestion(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/search")
    public List<Question> search(
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) String subject,
            @RequestParam(required = false) String chapter) {

        return service.search(year, subject, chapter);
    }

    @PostMapping
    public Question addQuestion(@RequestBody Question question) {
        return service.add(question);
    }

    @PostMapping("/bulk")
    public List<Question> addQuestions(@RequestBody List<Question> questions) {
        return service.addQuestions(questions);
    }

    @PutMapping("/{id}")
    public Question updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question) {

        return service.updateQuestion(id, question);
    }

    @DeleteMapping("/{id}")
    public void deleteQuestion(@PathVariable Long id) {
        service.deleteById(id);
    }
}