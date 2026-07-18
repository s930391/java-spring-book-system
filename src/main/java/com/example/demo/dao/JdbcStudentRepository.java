package com.example.demo.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import data.Course;
import data.Student;

@Repository
public class JdbcStudentRepository implements StudentRepository {
	
	private JdbcTemplate jdbcTemplate;
	
	public JdbcStudentRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}


	@Override
	public Iterable<Student> findALL() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Optional<Student> findByID(String id) {
		// TODO Auto-generated method stub
		List<Student> results = jdbcTemplate.query("select sid, password from Student where sid = ?", this::mapRowToStudent, id);
		return results.size() == 0 ? Optional.empty(): Optional.of(results.get(0));
	
	}

	@Override
	public Student save(Student course) {
		// TODO Auto-generated method stub
		return null;
	}
	
	private Student mapRowToStudent(ResultSet rs, int rowNum) throws SQLException {
	    Student student = new Student();
	    student.setId(rs.getString("sid"));
	    student.setPassword(rs.getString("password"));
	    
	    return student;
	}

}
