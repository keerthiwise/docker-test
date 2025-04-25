package com.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;


//service layer is the place all database operations
@Service
public class StudentService {
	@Autowired
	private StudentRepository repository;
	@Autowired
	private EntityManager entityManager;

	public Student createStudent(Student student) {
		Student s =repository.save(student);
		return s;
	}
	@Autowired
	private StudentService service;

	public boolean deleteStudentById(long id) {
		repository.deleteById(id);
		Optional<Student> op=repository.findById(id);
		if(op.isPresent()) {
			return true;
			
		}else {
			return false;
		}
		
	}

	public boolean findStudentById(long id) {
		repository.findById(id);
		Optional<Student> op=repository.findById(id);
		if(op.isPresent()) {
			return true;
			
		}else {
			return false;
		}
		
	}

	public Student updateStudent() {
	 Student s=new Student();
	 s.setId(1L);
	 s.setName("mike");
	 s.setEmail("mike@gamil");
	 s.setMobile("3444434");
	 return repository.save(s);
	}
	
	public Student getStudentByEmail() {
		Optional<Student> op=repository.findByEmail("kee@123");
		if(op.isPresent()) {
			Student student=op.get();
			return student;
		}
		return null;
	}
	
	public Student getStudentByMobile() {
		Optional<Student> op=repository.findByMobile("345676565");
		if(op.isPresent()) {
			Student student=op.get();
			return student;
		}
		return null;
	}
	
	public Iterable<Student> getAllRecords() {
		return repository.findAll();
		
	}
	
	public Student getStudentByMobileAndEmail() {
		Optional<Student> op=repository.findByEmailAndMobile
				("kee@123","345676565");
		if(op.isPresent()) {
			Student student=op.get();
			return student;
		}
		return null;
	}
//	public Student getStudentByMobileOrEmail() {
//		Optional<Student> op=repository.findByEmailOrMobile
//				("kee@123","345676511");
//		if(op.isPresent()) {
//			Student student=op.get();
//			return student;
//		}
//		return null;
//	}
	public Iterable<Student> getStudentByMobileOrEmail() {
		return repository.findByEmailOrMobile("ram@123","345676511");
		
	}
	
	public Student searchStudentByEmail() {
		Student student=repository.searchByEmail("ram@123");
		return student;
	}
	
	public Student searchStudentByMobile() {
		Student student=repository.searchByEmail("345676511");
		return student;
	}
	
	public Student searchStudentByMobileOrEmail() {
		Student op=repository.searchByMobileOrEmail("kee@123","345676565");
		return op;
	}
	
	public Set<Student> searchStudentByMobileAndEmail() {
	
		Set<Student> student = repository.searchByMobileAndEmail("345676565", "kee@123");
		return student;
	}
	
//	public Optional<Student> findByEmail(){
//		String email="kee@123";
//		TypedQuery<Student>query=entityManager.
//				createQuery("SELECT s FROM student s WHERE s.email=:email",Student.class);
//		
//		//JPQL query to find Student by email
////		String jpql="SELECT s FROM student s WHERE s.email=:email";
////		entityManager.createQuery(jpql,Student.class);
//		query.setParameter("email",email);
//		
//		Student student= query.getSingleResult();
//		return student;
//		
//	}
	
}
