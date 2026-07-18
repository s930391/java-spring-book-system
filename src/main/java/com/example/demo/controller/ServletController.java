package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.example.demo.bo.CourseBo;
import com.example.demo.bo.StudentBo;
import com.example.demo.bo.TakenBo;

import data.Course;
import data.Student;
import data.Taken;

@Controller
@SessionAttributes("student")
public class ServletController {

	@Autowired
	private StudentBo studentBo;

	@Autowired
	private CourseBo courseBo;

	@Autowired
	private TakenBo takenBo;

	// 處理登入問題
	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("student", new Student());
		return "login";
	}

	@PostMapping("/login")
	public String login(@ModelAttribute Student student, Model model) {
//		System.out.println(student.getId());
//		System.out.println(student.getPassword());
		if (studentBo.check(student.getId(), student.getPassword())) {
			return "redirect:/course";
		} else {
			model.addAttribute("error", "學號或密碼錯誤，請再試一次");
			return "login";
		}

	}

	// 顯示課程清單
	@GetMapping("/course")
	public String showCourseForm(Model model, @ModelAttribute Student student) {
		model.addAttribute("courseList", courseBo.findAllCourse());
		return "course";
	}

	// 將使用者選取的課程放入資料庫裡
	@PostMapping("/course")
	public String handleSelectedCourses(@ModelAttribute Student student,
			@RequestParam("selectedCourses") List<String> selectedCourses) {

		String studentId = student.getId();
		List<Taken> takenList = new ArrayList<>();
		for (String c : selectedCourses) {
			Taken t = new Taken(studentId, c);
			takenList.add(t);
		}
		// 呼叫bo，儲存Taken
		takenBo.Savetaken(takenList);
		// 回到success頁面
		return "redirect:/taken";
	}
	
	//顯示已成功選取的課程
	@GetMapping("/taken")
	public String showTakenForm(Model model, @ModelAttribute Student student) {
		// System.out.println("查詢" + student.getId() + "選取了哪些課程");
		Iterable<Taken> takenList = takenBo.findTakenByStudentId(student.getId());
		List<Course> courseList = new ArrayList<>();
		for(Taken t: takenList) {
			String cid = t.getCid();
			courseList.add(courseBo.findCourseById(cid));
		}
		//model.addAttribute("takenList", takenBo.findTakenByStudentId(student.getId()));
		model.addAttribute("takenList", courseList);
		return "success";
	}

}
