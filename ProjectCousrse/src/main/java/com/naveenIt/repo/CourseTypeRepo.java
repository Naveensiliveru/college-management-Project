package com.naveenIt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.naveenIt.entity.CourseType;
@Repository
public interface CourseTypeRepo extends JpaRepository<CourseType, Long> {

}
