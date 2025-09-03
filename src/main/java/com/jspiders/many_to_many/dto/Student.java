package com.jspiders.many_to_many.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {
	@Id
	private int StudentId;
	private String SName;
	private String email;
	private String password;
	@ManyToMany
	private List<Course> listofcourse=new ArrayList<Course>();
	public int getStudentId() {
		return StudentId;
	}
	public void setStudentId(int studentId) {
		StudentId = studentId;
	}
	public String getSName() {
		return SName;
	}
	public void setSName(String sName) {
		SName = sName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<Course> getListofcourse() {
		return listofcourse;
	}
	public void setListofcourse(List<Course> listofcourse) {
		this.listofcourse = listofcourse;
	}
	
	

}
