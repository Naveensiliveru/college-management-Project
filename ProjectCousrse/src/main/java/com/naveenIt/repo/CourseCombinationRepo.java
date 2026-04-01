package com.naveenIt.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.naveenIt.entity.CourseCombination;
@Repository
public interface CourseCombinationRepo extends JpaRepository<CourseCombination, Long> {
	

}
