package com.subject.management.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.subject.management.model.Subject;
import com.subject.management.repository.SubjectRepository;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectRepository repo;

    public SubjectController(SubjectRepository repo) {
        this.repo = repo;
    }

    // GET – View all subjects
    @GetMapping
    public List<Subject> getAllSubjects() {
        return repo.findAll();
    }

    // POST – Add subject
    @PostMapping
    public String addSubject(@RequestBody Subject subject) {
        repo.save(subject);
        return "Subject added successfully";
    }

    // PUT – Update subject
    @PutMapping("/{id}")
    public String updateSubject(@PathVariable int id,
                                @RequestBody Subject updatedSubject) {

        return repo.findById(id)
                .map(s -> {
                    s.setSubjectCode(updatedSubject.getSubjectCode());
                    s.setSubjectName(updatedSubject.getSubjectName());
                    repo.save(s);
                    return "Subject updated successfully";
                })
                .orElse("Subject not found");
    }

    // DELETE – Delete subject
    @DeleteMapping("/{id}")
    public String deleteSubject(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Subject deleted successfully";
        }
        return "Subject not found";
    }
}
