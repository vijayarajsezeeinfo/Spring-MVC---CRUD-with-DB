package com.example.dao;

import java.util.List;

import com.example.model.Student;

public interface StudentDao {
	
	Student getStudentById(Integer id);
	
	void saveStudent(Student student);

    List<Student> getAllStudents();
    
    void updateStudent(Student student);
    
    void deleteStudent(int id);
}
