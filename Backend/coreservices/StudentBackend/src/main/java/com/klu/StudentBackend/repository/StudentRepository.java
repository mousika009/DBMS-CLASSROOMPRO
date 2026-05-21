package com.klu.StudentBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.StudentBackend.model.Student;



@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	

}