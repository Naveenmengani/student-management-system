package com.tatastrive.StudentManagment;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service
public class Studentservice {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public String deleteStudent(Integer id) {
        studentRepository.deleteById(id);
        return "Student with id: " + id + " was deleted";
    }

    public Student updateStudent(Student student, Integer id) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existingStudent.setName(student.getName());
        existingStudent.setDept(student.getDept());
        existingStudent.setDob(student.getDob());

        return studentRepository.save(existingStudent);
    }

    public Student getStudent(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }
}