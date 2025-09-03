package com.jspiders.many_to_many.dto;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class Course {
	@Id
	private int courseId;
	private String coursename;
	private String duration;
	private int fees;
	@ManyToMany(mappedBy ="listofcourse")
	List<Student> listofStudent=new ArrayList<Student>();
	public List<Student> getListofStudent() {
		return listofStudent;
	}
	public void setListofStudent(List<Student> listofStudent) {
		this.listofStudent = listofStudent;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public String getCoursename() {
		return coursename;
	}
	public void setCoursename(String coursename) {
		this.coursename = coursename;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public int getFees() {
		return fees;
	}
	public void setFees(int fees) {
		this.fees = fees;
	}
	
	
	

}
