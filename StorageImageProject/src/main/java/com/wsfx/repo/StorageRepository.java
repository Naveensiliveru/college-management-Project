package com.wsfx.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wsfx.entity.ImageEntity;

public interface StorageRepository  extends JpaRepository<ImageEntity, Long>{

	 Optional<ImageEntity> findByName(String fileName);
}
