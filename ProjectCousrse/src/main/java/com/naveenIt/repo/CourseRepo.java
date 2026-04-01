package com.naveenIt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.naveenIt.entity.Course;
@Repository
public interface CourseRepo  extends JpaRepository<Course, Long>{

	
	

}
