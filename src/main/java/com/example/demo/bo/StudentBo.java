package com.example.demo.bo;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.StudentRepository;

import data.Student;

@Service
public class StudentBo {

	@Autowired
	private final StudentRepository studentRepo = null;

	public boolean check(String sid, String password) {

		Optional<Student> dbStudent = studentRepo.findByID(sid);
		if (dbStudent.isPresent() && dbStudent.get().getPassword().equals(password)) {
			// 登入成功
			return true;
		} else {
			// 登入失敗

			return false;
		}
	}

}
