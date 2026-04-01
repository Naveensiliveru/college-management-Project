package com.wsfx.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wsfx.entity.ImageData;

public interface StorageRepository  extends JpaRepository<ImageData, Integer>{

	
	Optional<ImageData> findByName(String fileName);
	
}
