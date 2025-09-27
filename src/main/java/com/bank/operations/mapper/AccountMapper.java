package com.bank.operations.mapper;

import com.bank.operations.data_transfer_object.Account_dto;
import com.bank.operations.entity.Account;

public class AccountMapper {

	public static Account mapToAccount(Account_dto dto)
	{
		Account ac = new Account(dto.getId(),dto.getAccountHolderName(),dto.getBalance());
		return ac;
	}
	
	
	public static Account_dto mapToAccountDt(Account ac)
	{
		Account_dto dto = new Account_dto(ac.getId(),ac.getAccountHolderName(),ac.getBalance());
		return dto;
	}
}
