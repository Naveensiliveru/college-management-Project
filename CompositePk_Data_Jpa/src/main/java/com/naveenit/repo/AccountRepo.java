package com.naveenit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.naveenit.entity.Account;
import com.naveenit.entity.AccountPk;

public interface AccountRepo  extends JpaRepository<Account, AccountPk>{
	/*
	 * @Query(value =" select*from account_table ", nativeQuery= true ) public List
	 * getUser();
	 */
}
