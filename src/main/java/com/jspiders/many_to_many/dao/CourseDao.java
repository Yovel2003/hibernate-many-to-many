package com.jspiders.many_to_many.dao;

import java.util.List;

import com.jspiders.many_to_many.dto.Course;
import com.jspiders.many_to_many.dto.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class CourseDao {
public static void insetCourse(int courseId,String coursename,String duration,int fees) {
	
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
	EntityManager manager = factory.createEntityManager();
	EntityTransaction transaction = manager.getTransaction();
	
	Course course = new Course();
	course.setCourseId(courseId);
	course.setCoursename(coursename);
	course.setDuration(duration);
	course.setFees(fees);	
	
	transaction.begin();
	manager.persist(course);
	transaction.commit();
	
	
}
public static void findbidirectional(int courseId) {

	EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
	EntityManager manager = factory.createEntityManager();
	
	Course course = manager.find(Course.class, courseId);
	List<Student> listofStudent = course.getListofStudent();
	
	for (Student student : listofStudent) {
		System.out.println(student.getSName());
		
	}
}

}
