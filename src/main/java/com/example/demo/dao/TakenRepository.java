package com.example.demo.dao;

import java.util.List;
import java.util.Optional;

import data.Course;
import data.Taken;

public interface TakenRepository {
	Iterable<Taken> findALL();
	void save(List<Taken> taken);
	Iterable<Taken> findById(String studentId);
}
