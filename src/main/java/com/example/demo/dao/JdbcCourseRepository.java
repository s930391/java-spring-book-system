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
public class JdbcCourseRepository implements CourseRepository {
	
	private JdbcTemplate jdbcTemplate;
	
	public JdbcCourseRepository(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Iterable<Course> findALL() {
	    return jdbcTemplate.query(
	        "select cid, name, author, publisher from Course",
	        this::mapRowToCourse
	    );
	}

	@Override
	public Optional<Course> findByID(String id) {
	    List<Course> results = jdbcTemplate.query(
	        "select cid, name, author, publisher from Course where cid = ?",
	        this::mapRowToCourse,
	        id
	    );
	    return results.size() == 0 ? Optional.empty() : Optional.of(results.get(0));
	}

	private Course mapRowToCourse(ResultSet rs, int rowNum) throws SQLException {
	    Course course = new Course();
	    course.setCid(rs.getString("cid"));
	    course.setCourseName(rs.getString("name"));
	    course.setAuthor(rs.getString("author"));
	    course.setPublisher(rs.getString("publisher"));
	    return course;
	}


}
