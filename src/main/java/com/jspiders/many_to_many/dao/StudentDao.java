package com.jspiders.many_to_many.dao;

import java.util.List;
import java.util.Scanner;

import com.jspiders.many_to_many.dto.Course;
import com.jspiders.many_to_many.dto.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDao {
	public static Scanner scn = new Scanner(System.in);

	public static void insertStudent(int StudentId, String SName, String email, String password) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();

		Student student = new Student();

		student.setStudentId(StudentId);
		student.setSName(SName);
		student.setEmail(email);
		student.setPassword(password);

		List<Course> listofcourse = student.getListofcourse();
		System.out.println("enter the number of course:");
		int n = scn.nextInt();
		for (int i = 1; i <= n; i++) {
			System.out.println("enter course id:");
			int id = scn.nextInt();
			Course course = manager.find(Course.class, id);
			listofcourse.add(course);

//			student.getListofcourse().add(course);

		}
		student.setListofcourse(listofcourse);
		transaction.begin();
		manager.persist(student);
		transaction.commit();

	}
	public static void findbidirectional(int StudentId ) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("development");
		EntityManager manager = factory.createEntityManager();
		
		Student student = manager.find(Student.class, StudentId);
		List<Course> listofcourse = student.getListofcourse();
		for (Course course : listofcourse) {
			System.out.println(course.getCoursename());
		}
		
		
	}

}
