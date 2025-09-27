package com.bank.operations.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.operations.entity.Account;

public interface Account_repository extends JpaRepository<Account, Long>{

}
