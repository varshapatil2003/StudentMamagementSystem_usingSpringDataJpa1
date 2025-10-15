package edu.cjc.StudentManagementSystem_SpringBoot.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import edu.cjc.StudentManagementSystem_SpringBoot.app.model.Student;
import edu.cjc.StudentManagementSystem_SpringBoot.app.servicei.StudentServiceI;

@Controller
public class AdminController {
	
	@Autowired
	StudentServiceI ssi;
	
	@RequestMapping(value = "/")
	public String preLogin() {
		return "login";
	}
	
	
	@RequestMapping("/log")
	public String login(@RequestParam("username") String username , @RequestParam("password") String password , Model m) {
		if(username.equals("admin") && password.equals("admin")) {
			List<Student> list = ssi.getAllStudents();
			m.addAttribute("data" , list);
			return "adminscreen";
			
		}
		
		else {
			m.addAttribute("msg" , "enter valid creadential...!");
			return "login";
		}
	}
	
	@RequestMapping("/enroll_student")
	public String saveStudents(@ModelAttribute Student s , Model m) {
		ssi.saveStudents(s);
		List<Student> list = ssi.getAllStudents();
		m.addAttribute("data" , list);
		
		return "adminscreen";
	}
	
	
	@RequestMapping("/search")
	public String getBatchStudent(@RequestParam("batchNumber") String batchNumber , Model m) {
		List<Student> list = ssi.getStudentByBatch(batchNumber);
		if(list.size()>0) {
			m.addAttribute("data" , list);
		
		}else {
			//List<Student> l = ssi.getAllStudents();
			//m.addAttribute("data" , l);
			m.addAttribute("message" , "No record found");
		}
		
		return "adminscreen";
	}

	
	@RequestMapping("/remove")
	public  String deleteStudent(@RequestParam("studentId") int studentId , Model m) {
		ssi.deleteStudent(studentId);
		
		List<Student> list = ssi.getAllStudents();
		m.addAttribute("data" , list);
		return "adminscreen";
	}
	
	@RequestMapping("/fees")
	public String payFees(@RequestParam("id") int studentId , Model m) {
		Student stu = ssi.payfees(studentId );
		m.addAttribute("st" , stu);
		return "fees";
		
	}
	
	@RequestMapping("/payfees")
	public String payFees(@RequestParam("studentid") int studentId ,@RequestParam("amount") double amt ,  Model m) {
		ssi.feesUpdate(studentId, amt);
		List<Student> list = ssi.getAllStudents();
		m.addAttribute("data"  , list);
		return "adminscreen";
	}
	
	@RequestMapping("/batch")
	public String batch(@RequestParam("id") int StudentId , Model m) {
		Student s = ssi.batch(StudentId);
		m.addAttribute("st" , s);
		return "batchShift";
	}
	
	@RequestMapping("/batchshift")
	public String batchShift(@RequestParam("studentid") int studentId , @RequestParam("batchNumber") String batchNumber , Model m) {
		ssi.batchShift(studentId , batchNumber);
		List<Student> list = ssi.getAllStudents();
		m.addAttribute("data" , list);
		return "adminscreen";
	}
	
	
	
	

}
