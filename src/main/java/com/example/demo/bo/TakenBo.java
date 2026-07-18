package com.example.demo.bo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.TakenRepository;

import data.Student;
import data.Taken;

@Service
public class TakenBo {

	@Autowired
	private final TakenRepository takenRepo = null;

	public void Savetaken(List<Taken> takenList) {
		takenRepo.save(takenList);
	}
	
	public Iterable<Taken> findTakenByStudentId(String studentID){
		 return takenRepo.findById(studentID);
	}
	
	
	
}
