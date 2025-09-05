package in.sp.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.sp.main.entity.Student;
import in.sp.main.service.StudentService;

@Controller
public class MyController {
	
	@Autowired
	private StudentService service;

	@GetMapping("/home")
	public String home() {
		return "home"; //return a view page html file -->home.html
	}
	@GetMapping("/students")
	public String getAllStudents(Model model) {
		
		model.addAttribute("students",service.getAllStudent());
		return "students";
	}
	
	@GetMapping("students/new")
	public String createStudentForm(Model model) {
		Student student=new Student(); // Student object purpose:::-->to hold the student data
		
		model.addAttribute("students",student);
		return "create-student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		
		service.saveStudent(student);
		return "redirect:/students";
		
	}
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model) {
	     model.addAttribute("student",service.getById(id));
	     
	     return "edit_student";
	}
	
	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
		
		Student existingStd=service.getById(id);
		existingStd.setFirstName(student.getFirstName());
		existingStd.setLastName(student.getLastName());
		existingStd.setEmail(student.getEmail());
		
		service.saveStudent(existingStd);
		
		return "redirect:/students";
	}
	
	@GetMapping("/students/{id}")
	public String deleteById(@PathVariable int id) {
		
		service.deleteById(id);
		 
		
		return "redirect:/students";
	}
	
	
	
}
