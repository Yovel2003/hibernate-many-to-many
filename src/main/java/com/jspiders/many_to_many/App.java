package com.jspiders.many_to_many;

import com.jspiders.many_to_many.dao.CourseDao;
import com.jspiders.many_to_many.dao.StudentDao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
//    	StudentDao.insertStudent(3, "logesh", "logesh@gmail.com", "5678");
//    	CourseDao.insetCourse(1, "java", "50 days", 5000);
//    	CourseDao.insetCourse(2, "sql", "30 days", 3000);
//    	CourseDao.insetCourse(3, "web tech", "40 days", 3500);
//    	CourseDao.insetCourse(4, "react js", "35 days", 4000);
//    	CourseDao.insetCourse(5, "hibernate", "33 days", 2500);
//    	CourseDao.findbidirectional(1);
    	StudentDao.findbidirectional(3);
    	
    	
    }
}
