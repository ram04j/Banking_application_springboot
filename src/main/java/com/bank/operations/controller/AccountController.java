package com.bank.operations.controller;

import java.util.Map;

import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.operations.data_transfer_object.Account_dto;
import com.bank.operations.service.AccountService;



@RestController
@RequestMapping(value = "/api/accounts")
public class AccountController {
	
	
//	@Autowired
	private AccountService service;

	public AccountController(AccountService service) {
		this.service = service;
	}
	
	
	//add account REST API
	@PostMapping(value = "/add")
	public ResponseEntity<Account_dto> addAccount(@RequestBody Account_dto dto)
	{
		return new ResponseEntity<>(service.createAccount(dto),HttpStatus.CREATED);
	}
	
	
	//get account REST API
	@GetMapping(value = "/get/{id}")
	public ResponseEntity<Account_dto> getAccountById(@PathVariable Long id)
	{
		Account_dto dto = service.getAccount(id);
		return ResponseEntity.ok(dto);
	}
	
	
	//deposit REST API
	@PutMapping(value = "{id}/deposit")
	public ResponseEntity<Account_dto> deposite(@PathVariable Long id, @RequestBody Map<String,Double> request)
	{
		Double amount = request.get("amount");
		
		Account_dto dto = service.depositeAmount(id, amount);
		
		return ResponseEntity.ok(dto);
	}
	
	//withdraw REST API
	@PutMapping(value = "{id}/withdraw")
	public ResponseEntity<Account_dto> withdraw(@PathVariable Long id, @RequestBody Map<String,Double> request)
	{
		Double amount = request.get("amount");
		
		Account_dto dto = service.withdraw(id, amount);
		
		return ResponseEntity.ok(dto);
	}
	
	
	//getAllAccounts REST API
	@GetMapping(value = "/getAll")
	public ResponseEntity<List<Account_dto>> getAllAccounts()
	{
		List<Account_dto> accounts = service.getAllAccounts();
		return ResponseEntity.ok(accounts);
	}
	
	
	//deleteAccount REST API
	@DeleteMapping(value = "/delete/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id)
	{
		service.deleteAccount(id);
		return ResponseEntity.ok("Account is Succesfully deleted from database");
	}
	
	
	
	
	
}
