package com.example;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.hibernate.Transaction;
import org.hibernate.query.Query;


@RestController
public class MyController {

	@Autowired
	SessionFactory sf;
	
	@PostMapping("/add")
	public String add()
	{
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		Student obj = new Student();
		obj.setSid(101);
		obj.setSname("Aditya");
		obj.setSphone(9359527446l);
		s.persist(obj);
		t.commit();
		s.close();
		return "student added";
		
		
	}
	@GetMapping("/show")
	public  List<Student> display()
	{
		Session s = sf.openSession();
		Query<Student> q =s.createQuery("from Student",Student.class);
		List<Student> data = q.list();
		return data;
	}
	@PatchMapping("/update")
	public String update(int id, String newName, long newPh) {
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		
		Student obj = s.get(Student.class, id);
		obj.setSname(newName);
		obj.setSphone(newPh);
		s.merge(obj);
		t.commit();
		s.close();
		return "Student Updated!";
	}
	@DeleteMapping("/delete")
	public String remove(int roll)
	{
		Session s = sf.openSession();
		Transaction t = s.beginTransaction();
		Student obj = s.get(Student.class,roll);
		s.remove(obj);
		t.commit();
		s.close();
		return "student deleted";
	}
}
