package com.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demo.repository.StudentRepository;
import com.demo.service.StudentService;
import com.demo.entity.*;

@SpringBootTest
class DemoApplicationTests {
	
	@Autowired
	private StudentService service;
	@Autowired
	private StudentRepository repository;
	
	
	@Test
	public void createStudentRegistration() {
		Student s = new Student();
		s.setId(3L);
		s.setName("keer");
		s.setEmail("keer@123");
		s.setMobile("145676511");
		service.createStudent(s);
		Student student = service.createStudent(s);
		assertEquals(s.getId(),student.getId());
		assertEquals(s.getName(),student.getName());
		assertEquals(s.getMobile(),student.getMobile());
		System.out.println(student.getMobile());
		System.out.println(s.getMobile());
	}
	
	@Test
	void saveStudent() {
		Student s = new Student();
		s.setId(1L);
		s.setName("kee");
		s.setEmail("kee@123");
		s.setMobile("345676565");
		repository.save(s);
	}
//	@Test
//	void deleteStudent() {
//		repository.deleteById(1L);
//	}

//@Test
//void deleteStudent() {
//	Optional<Student> op=repository.findById(10L);
//	if(op.isPresent()) {
//		System.out.println("present");
//		
//	}else {
//		System.out.println("null ref");
//	}
	//deleting record
	@Test
	void deleteStudent() {
		boolean actualValue =service.deleteStudentById(10L);
		boolean expectValue= false;
		assertEquals(expectValue, actualValue);
	}
	
	@Test
	void findStudentById() {
		boolean actualValue =service.findStudentById(10L);
		boolean expectValue= true;
		assertEquals(expectValue, actualValue,"recored not found");
	}
	
	@Test
	void updateStudent() {
		 Student updatedRecord =service.updateStudent();
		
		assertEquals(1L, updatedRecord.getId());
		assertEquals("stallin",updatedRecord.getName());
		
	}
	@Test
	void getStudentByEmail() {
		Student student=service.getStudentByEmail();
		System.out.println(student.getEmail());
		System.out.println(student.getName());
		System.out.println(student.getId());
		System.out.println(student.getMobile());


	}
	
	@Test
	void getStudentByMobile() {
		Student student=service.getStudentByEmail();
		System.out.println(student.getId());
		System.out.println(student.getName());
		System.out.println(student.getEmail());
		System.out.println(student.getMobile());


	}
	@Test
	void getAllRecords() {
		Iterable<Student> allRecords = service.getAllRecords();
		for(Student s: allRecords) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getEmail());
			System.out.println(s.getMobile());
		}
	}
	@Test
	void getStudentByEmailAndMobile() {
		Student student=service.getStudentByMobileAndEmail();
		System.out.println(student.getId());
		System.out.println(student.getName());
		System.out.println(student.getEmail());
		System.out.println(student.getMobile());
}
	
//	@Test
//	void getStudentByEmailOrMobile() {
//		Student student=service.getStudentByMobileOrEmail();
//		System.out.println(student.getId());
//		System.out.println(student.getName());
//		System.out.println(student.getEmail());
//		System.out.println(student.getMobile());
//}
	
	@Test
	void getStudentByEmailOrMobile() {
		Iterable<Student> allRecords = service.getStudentByMobileOrEmail();
		for(Student s: allRecords) {
			System.out.println(s.getId());
			System.out.println(s.getName());
			System.out.println(s.getEmail());
			System.out.println(s.getMobile());
		}
	}
	
	@Test
	void searchStudentByEmail() {
		Student stud=service.searchStudentByEmail();
		System.out.println(stud.getId());
		System.out.println(stud.getEmail());
		System.out.println(stud.getEmail());
	}
	
//	@Test
//	void searchStudentByMobile() {
//		Student stud=service.searchStudentByMobile();
//		System.out.println(stud.getId());
//		System.out.println(stud.getEmail());
//		System.out.println(stud.getEmail());
//	}
//	
//	@Test
//	void searchStudentByEmailOrMobile() {
//		Student s = service.searchStudentByMobileOrEmail();
//		 
//			System.out.println(s.getId());
//			System.out.println(s.getName());
//			System.out.println(s.getEmail());
//			System.out.println(s.getMobile());
//		
//	}
//	
	@Test
	void searchByMobileAndEmail() {
		Set<Student> s = service.searchStudentByMobileAndEmail();
		 for(Student ss: s) {
			System.out.println(ss.getId());
			System.out.println(ss.getName());
			System.out.println(ss.getEmail());
			System.out.println(ss.getMobile());
}
}
//	
//	void searchByEntityOption() {
//		Student s=service.findByEmail();
//		System.out.println(s.getId());
//	}
	
	
	
}


