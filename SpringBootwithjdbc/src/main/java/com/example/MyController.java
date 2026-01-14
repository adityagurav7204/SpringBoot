
package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	ArrayList<Student> s = new ArrayList<Student>();
	Connection c;
	
	@RequestMapping("/setup")
	public String init() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		c = DriverManager.getConnection("jdbc:mysql://localhost:3306/kiran", "root", "aditya@7204");
		return "JDBC Setup Done!";
	}
	
	@PostMapping("/add")
	public String add(int roll, String name, String addr) throws Exception {
		PreparedStatement stmt = c.prepareStatement("insert into students values(?,?,?);");
		stmt.setInt(1, roll);
		stmt.setString(2, name);
		stmt.setString(3, addr);
		stmt.executeUpdate();
		return "Student Added!";
	}
	
	@GetMapping("/display")
	public ArrayList<Student> display() throws Exception {
		PreparedStatement stmt = c.prepareStatement("select * from students;");
		ResultSet rs = stmt.executeQuery();
		
		ArrayList<Student> data = new ArrayList<Student>();
		
		while (rs.next()) {
			Student s = new Student(rs.getInt("roll"), rs.getString("name"), rs.getString("addr"));
			data.add(s);
		}
		return data;
	}
	
	@GetMapping("/find")
	public Student find(int n) throws Exception {

		PreparedStatement stmt = c.prepareStatement("select * from students where roll = ?;");
		stmt.setInt(1, n);
		ResultSet rs = stmt.executeQuery();
		
		if(rs.next()) {
			Student s = new Student(rs.getInt("roll"), rs.getString("name"), rs.getString("addr"));
			return s;
		}
		else 
			return null;
	}
	
	@DeleteMapping("/delete")
	public String delete(int n) throws Exception {
		PreparedStatement stmt = c.prepareStatement("delete from students where roll = ?;");
		stmt.setInt(1, n);
		stmt.executeUpdate();
		return "Student Deleted!";
	}
	
	@PatchMapping("/update")
	public String update(int roll, String newName, String newAddr) throws Exception {
		PreparedStatement stmt = c.prepareStatement("update students set name = ?, addr = ? where roll = ?;");
		stmt.setString(1, newName);
		stmt.setString(2, newAddr);
		stmt.setInt(3, roll);
		stmt.executeUpdate();
		return "Student Updated!";
	}
}