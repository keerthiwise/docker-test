package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.security.Provider.Service;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;
import com.demo.service.StudentService;

@SpringBootTest
class Demo1ApplicationTests {
	
//	@Autowired
//	private StudentRepository repository;
	
	private StudentService service;

//	@Test
//	void SaveReopsitory() {
//		
//		Student s=new Student();
//		s.setId(1L);
//		s.setName("srii");
//		s.setEmail("kee@gamil.com");
//		s.setMobile("65564");
//		repository.save(s);
//	}
//	@Test
//	void deleteStudent() {
//		Optional<Student> op=repository.findById(1L);
//		if(op.isPresent()){
//			System.out.println("present");
//		}
//		else {
//			System.out.println("null");
//		}
//		System.out.println(op.isPresent());
//	}
	
	@Test
	void deleteStudent () {
		boolean actualValue=service.deleteStudentById(1L);
		boolean expectedValue=false;
		assertEquals(expectedValue,actualValue);
		
	}

}
