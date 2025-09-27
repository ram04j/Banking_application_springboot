package com.bank.operations.service;

import java.util.List;

import com.bank.operations.data_transfer_object.Account_dto;

public interface AccountService {

	Account_dto createAccount(Account_dto account);
	
	Account_dto getAccount(Long id);
	
	Account_dto depositeAmount(Long id,double amount);
	
	Account_dto withdraw(Long id,double amount);
	
	List<Account_dto> getAllAccounts();
	
	void deleteAccount(Long id);
	
}
