package com.demo.repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.demo.entity.Student;


public interface StudentRepository extends CrudRepository<Student, Long>{

	
	
	// finder methods
	
	//findByVariableName
	Optional<Student> findByEmail(String email);
	Optional<Student> findByMobile(String mobile);
	Optional<Student>findByEmailAndMobile(String email, String mobile);
	Iterable<Student> findByEmailOrMobile(String email, String mobile);
	
	//JPQL
	@Query("select s from Student s where s.email=:x")
	Student searchByEmail(@Param("x") String email);
	
	@Query("select t from Student t where t.mobile=:x")
	Student searchByMobile(@Param("x") String mobile);
	
	@Query("select t from Student t where t.mobile=:mobile or t.email=:email")
	Student searchByMobileOrEmail(@Param("mobile") String mobile,@Param("email") String email);

	@Query("select t from Student t where t.mobile=:mobile and t.email=:email")
	Set<Student> searchByMobileAndEmail(@Param("mobile") String mobile,@Param("email") String email);


}
