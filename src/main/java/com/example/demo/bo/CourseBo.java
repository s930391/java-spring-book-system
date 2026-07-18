package com.example.demo.bo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.CourseRepository;

import data.Course;
import data.Student;

@Service
public class CourseBo {
	
	@Autowired
	private final CourseRepository courseRepo = null;
	//檢查是否課堂已選取
	
	public Iterable<Course> findAllCourse(){
		return courseRepo.findALL();
	}
	
	public Course findCourseById(String cid){
		
		Optional<Course> course = courseRepo.findByID(cid);
		return course.orElse(null);
		
	}
}
