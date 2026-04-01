package com.naveenit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.naveenit.entity.EmpApp;

public interface EmpRepo   extends JpaRepository< EmpApp, Integer>{

}
