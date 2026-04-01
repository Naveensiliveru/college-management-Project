package com.naveenIt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.naveenIt.entity.Course;
import com.naveenIt.repo.CourseRepo;

public class CourseService {
 private final CourseRepo  courseRepo;
	@Autowired   
    public CourseService(CourseRepo courseRepo) {
	super();
	this.courseRepo = courseRepo;
}


	
		public Course saveCourse( Course course) {
	    	
	    	return courseRepo .save(course);
	    }

		  
		   public List<Course> getAllCourses(){
			   
			    return   courseRepo.findAll();
			    
		   }
}