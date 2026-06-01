package com.example.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.model.Student;

@Repository
public class StudentDaoImpl implements StudentDao {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public Student getStudentById(Integer id) {
		String sql="SELECT * FROM STUDENT WHERE id=?";
	 return	jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Student.class), id);
	}

	@Override
	public void saveStudent(Student student) {
		String sql="INSERT INTO STUDENT(id,name,course) values(?,?,?)";
		jdbcTemplate.update(sql,student.getId(),student.getName(),student.getCourse());
	}

	@Override
	public List<Student> getAllStudents() {
      String sql="SELECT * FROM STUDENT";
      
      return jdbcTemplate.query(sql, new BeanPropertyRowMapper(Student.class));
    
	}
	
	@Override
	public void updateStudent(Student student) {
		String sql="UPDATE STUDENT SET name=? , course=? where id=?";
		jdbcTemplate.update(sql, student.getName(),student.getCourse(),student.getId());
		
	}
	
	@Override
	public void deleteStudent(int id) {

	    String sql = "DELETE FROM student WHERE id=?";

	    jdbcTemplate.update(sql, id);
	}

}
