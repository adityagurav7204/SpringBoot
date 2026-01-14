package com.example;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="People")
public class Student {

	@Id
	@Column(name="roll")
	int sid;
	@Column(name="nameofperson")
	String sname;
	@Column(name="contact")
	long sphone;

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public long getSphone() {
		return sphone;
	}

	public void setSphone(long sphone) {
		this.sphone = sphone;
	}

	public Student(int sid, String sname, long sphone) {

		this.sid = sid;
		this.sname = sname;
		this.sphone = sphone;
	}

	public Student() {
	}

	@Override
	public String toString() {
		return "Student [sid=" + sid + ", sname=" + sname + ", sphone=" + sphone + "]";
	}

}
