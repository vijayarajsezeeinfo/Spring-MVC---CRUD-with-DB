package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.model.Student;
import com.example.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	StudentService studentService;

	@GetMapping("/home")
	public String home() {
		return "home";
	}

	@GetMapping("/about")
	public String about() {
		return "about";
	}

	// Get All
	@GetMapping("/students")
	public String getStudents(Model model) {
		model.addAttribute("students", studentService.getAllStudents());
		return "student-list";
	}

	// Insert data
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute Student student) {

		studentService.addStudent(student);

		return "redirect:/students";
	}

	// show add student form
	@GetMapping("/student-form")
	public String showForm() {
		return "student-form";
	}

	@GetMapping("/editStudent")
	public String editStudent(@RequestParam("id") int id, Model model) {
		Student student = studentService.getStudentById(id);
		model.addAttribute("student", student);
		return "edit-student";
	}

	// Update Student

	@PostMapping("/updateStudent")
	public String updateStudent(@ModelAttribute Student student) {

		studentService.updateStudent(student);
		return "redirect:/students";
	}

	@GetMapping("/deleteStudent")
	public String deleteStudent(@RequestParam("id") int id) {
		studentService.deleteStudent(id);
		return "redirect:/students";
	}
}