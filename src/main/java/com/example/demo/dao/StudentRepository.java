package com.example.demo.dao;

import java.util.Optional;

import data.Student;

public interface StudentRepository {
	
	Iterable<Student> findALL();
	Optional<Student> findByID(String id);
	Student save(Student student);

}
