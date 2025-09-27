package com.bank.operations.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bank.operations.data_transfer_object.Account_dto;
import com.bank.operations.entity.Account;
import com.bank.operations.mapper.AccountMapper;
import com.bank.operations.repository.Account_repository;
import com.bank.operations.service.AccountService;


@Service
public class AccountServiceImpl implements AccountService{

	
//	@Autowired
	private Account_repository account_repo;
	
	public AccountServiceImpl(Account_repository account_repo)
	{
		this.account_repo = account_repo;
	}
	
	
	@Override
	public Account_dto createAccount(Account_dto dto) {
		
		Account ac = AccountMapper.mapToAccount(dto);
		Account saved = account_repo.save(ac);
		return AccountMapper.mapToAccountDt(saved);
	}


	@Override
	public Account_dto getAccount(Long id) {
		
		Account account = account_repo.findById(id).orElseThrow(()->new RuntimeException("The account with this id "+id+" is does not exist"));
		return AccountMapper.mapToAccountDt(account);
	}


	@Override
	public Account_dto depositeAmount(Long id, double amount) {
		
		Account account = account_repo.findById(id).orElseThrow(()->new RuntimeException("The account with this id "+id+" is does not exist"));
		
		double total = account.getBalance()+amount;
		
		account.setBalance(total);
		
		Account_dto dto = AccountMapper.mapToAccountDt(account);
		
		return dto;
		
	}


	@Override
	public Account_dto withdraw(Long id, double amount) {
		Account account = account_repo.findById(id).orElseThrow(()->new RuntimeException("The account with this id "+id+" is does not exist"));
		if(account.getBalance()<amount)
		{
			throw new RuntimeException("insufficient balance please try again");
		}
		
		Double balance = account.getBalance()-amount;
		
		account.setBalance(amount);
		Account ac = account_repo.save(account);
		return AccountMapper.mapToAccountDt(ac);

	}

	@Override
	public List<Account_dto> getAllAccounts() {
		
		List<Account> allAccounts = account_repo.findAll();
		
		return allAccounts.stream().map((Account)->AccountMapper.mapToAccountDt(Account)).collect(Collectors.toList());
	}


	@Override
	public void deleteAccount(Long id) {
		Account account = account_repo.findById(id).orElseThrow(()->new RuntimeException("The account with this id "+id+" is does not exist"));
		
		account_repo.deleteById(id);

	}
	
	
	
}
