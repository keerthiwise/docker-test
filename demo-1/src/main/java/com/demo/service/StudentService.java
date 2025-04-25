package com.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;

public class StudentService {
 
	@Autowired
	private StudentService service;
	@Autowired
	private StudentRepository repository;
	public Student createStudent(Student student)
	{
		Student s = repository.save(student);
		return s;
	}

	
	public boolean deleteStudentById(Long id) {
		repository.deleteById(id);
		Optional<Student> op=repository.findById(id);
		if(op.isPresent()) {
			return true;
			
		}else
		{
			return false;
		}
		
	}
}
