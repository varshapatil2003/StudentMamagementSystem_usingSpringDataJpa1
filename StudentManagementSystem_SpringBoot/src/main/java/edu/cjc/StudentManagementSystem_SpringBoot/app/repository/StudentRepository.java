package edu.cjc.StudentManagementSystem_SpringBoot.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cjc.StudentManagementSystem_SpringBoot.app.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{

	List<Student> findAllByBatchNumber(String batchNumber);

	
	
	//void batchshift(String batchNumber, int studentId);	
	
	

}
