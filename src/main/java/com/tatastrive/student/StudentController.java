package com.tatastrive.student;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/students", "/api/Student"})
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping({"", "/all"})
    public List<Student> list() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Student get(@PathVariable int id) {
        return service.find(id);
    }

    @PostMapping({"", "/add"})
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody StudentRequest input) {
        return service.create(input);
    }

    @PutMapping("/{id}")
    public Student replace(@PathVariable int id, @Valid @RequestBody StudentRequest input) {
        return service.update(id, input);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        service.delete(id);
    }
}
