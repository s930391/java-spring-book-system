package com.example.demo.dao;

import java.util.Optional;

import data.Course;

public interface CourseRepository {
	Iterable<Course> findALL();
	Optional<Course> findByID(String id);
	//Course save(Course course);

}
