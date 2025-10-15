package edu.cjc.StudentManagementSystem_SpringBoot.app.servicei;

import java.util.List;

import edu.cjc.StudentManagementSystem_SpringBoot.app.model.Student;

public interface StudentServiceI {

	public void saveStudents(Student s);
	public List<Student>  getAllStudents();
	public List<Student> getStudentByBatch(String batchNumber);
	public void deleteStudent(int studentId);
	public Student payfees(int studentId);
	public void feesUpdate(int studentId, double amt);
	public Student batch(int studentId);
	public void batchShift(int studentId, String batchNumber);
	

}
