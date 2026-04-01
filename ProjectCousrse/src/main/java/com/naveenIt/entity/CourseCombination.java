package com.naveenIt.entity;

import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class CourseCombination {
	 private Long id;
	   @ManyToOne
	    @JoinColumn(name = "course_type_id", nullable = false)
	  private CourseType courseType;
	   
	   @ManyToOne
	    @JoinColumn(name = "course_id", nullable = false)
	  private Course course;

}
