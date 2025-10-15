package edu.cjc.StudentManagementSystem_SpringBoot.app.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.cjc.StudentManagementSystem_SpringBoot.app.model.Student;
import edu.cjc.StudentManagementSystem_SpringBoot.app.repository.StudentRepository;
import edu.cjc.StudentManagementSystem_SpringBoot.app.servicei.StudentServiceI;

@Service
public class StudentImpl implements StudentServiceI{
	
	@Autowired
	StudentRepository sr;

	@Override
	public void saveStudents(Student s) {
		sr.save(s);
		
	}

	@Override
	public List<Student> getAllStudents() {
		
		return sr.findAll();
	}

	@Override
	public List<Student> getStudentByBatch(String batchNumber) {
		
		return sr.findAllByBatchNumber(batchNumber);
	}

	
	@Override
	public void deleteStudent(int studentId) {
		sr.deleteById(studentId);
		
	}

	@Override
	public Student payfees(int studentId) {
		
		return sr.findById(studentId).get();
	}

	@Override
	public void feesUpdate(int studentId, double amt) {
		Student s = sr.findById(studentId).get();
		
		
		double totalamt = s.getFeespaid()+amt;
		s.setFeespaid(totalamt);
		sr.save(s);
		
	}

	@Override
	public Student batch(int studentId) {
		
		return sr.findById(studentId).get();
	}

	@Override
	public void batchShift(int studentId, String batchNumber) {
		//sr.batchshift(batchNumber , studentId);
		Student s = sr.findById(studentId).get();
		s.setBatchNumber(batchNumber);
		sr.save(s);
	}

	
	
		
	}
	


