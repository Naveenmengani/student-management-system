package com.tatastrive.StudentManagment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/Student")
public class StudentController {
	@Autowired
	private Studentservice studentService;
	
	@GetMapping("/all")
	public List<Student> getAllStudent()
	{
		return studentService.getAllStudents();
	}
	@PostMapping("/add")
	public Student addStudent(@RequestBody Student student) {
		return studentService.createStudent(student);
	}
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Integer id) {
		return studentService.deleteStudent(id);
	}
	@PutMapping("/{id}")
	public Student updateStudent(@RequestBody Student student, @PathVariable Integer id) {
		return studentService.updateStudent(student, id);
		
	}
}