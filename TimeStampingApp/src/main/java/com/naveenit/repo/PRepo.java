package com.naveenit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naveenit.entity.ProductAp;

public interface PRepo extends JpaRepository<ProductAp, Integer> {

}
