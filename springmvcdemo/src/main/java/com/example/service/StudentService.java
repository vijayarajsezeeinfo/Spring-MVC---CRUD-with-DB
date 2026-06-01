package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dao.StudentDao;
import com.example.model.Student;

@Service
public class StudentService {
	
	@Autowired
	StudentDao studentDao;
	
  public Student getStudentById(Integer id) {
	return  studentDao.getStudentById(id);
  }
  
  public List<Student> getAllStudents(){
	  return studentDao.getAllStudents();
  }
  
  public void addStudent(Student student) {
	  studentDao.saveStudent(student);
  }
  
  public void updateStudent(Student student) {
	  studentDao.updateStudent(student);
  }
  
  public void deleteStudent(int id) {
	    studentDao.deleteStudent(id);
	}
  
}
