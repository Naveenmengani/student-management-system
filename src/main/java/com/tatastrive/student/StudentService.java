package com.tatastrive.student;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional(readOnly = true)
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> all() {
        return repository.findAll();
    }

    public Student find(int id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
    }

    @Transactional
    public Student create(StudentRequest input) {
        Student record = new Student();
        input.copyTo(record);
        return repository.save(record);
    }

    @Transactional
    public Student update(int id, StudentRequest input) {
        Student record = find(id);
        input.copyTo(record);
        return repository.save(record);
    }

    @Transactional
    public void delete(int id) {
        repository.delete(find(id));
    }
}
