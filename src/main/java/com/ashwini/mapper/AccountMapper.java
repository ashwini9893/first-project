package com.ashwini.mapper;


import com.ashwini.dto.AccountDto;
import com.ashwini.entities.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto accountDto)
    {
        Account account = new Account(
                accountDto.id(),    //getId(),
                accountDto.accountHolderName(), //getAccountHolderName(),
                accountDto.balance()  //getBalance()
        );
        return account;
    }

    public static AccountDto mapToAccountDto(Account account)
    {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
