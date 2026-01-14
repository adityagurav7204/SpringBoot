package com.example;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	ArrayList<Student> s = new ArrayList<Student>();
	
	@PostMapping("/add")
	public String add(int a, String b, String c) {
		Student obj = new Student(a, b, c);
		s.add(obj);
		return "Student Added!";
	}
	
	@GetMapping("/display")
	public ArrayList<Student> display() {
		return s;
	}
	
	@GetMapping("/find")
	public String find(@RequestParam(defaultValue = "5") int n) {

		for (int i = 0; i < s.size(); i++) {
			if(s.get(i).roll == n)
				return s.get(i).toString();
		}
		return "Student Not Found!";
	}
	
	@DeleteMapping("/delete")
	public String delete(int n) {

		for (int i = 0; i < s.size(); i++) {
			if(s.get(i).roll == n)
				s.remove(i);
		}
		return "Student Deleted!";
	}
}