package com.sjprogramming.bankapp.service;

import java.util.List;

import com.sjprogramming.bankapp.entity.Account;

public interface Accountservice {
public Account ctreateaccount(Account account);
 
public Account getaccountbyaccountno(Long accountno);
public List<Account>getallaccounts();
public Account depositmoney(Long accountno, Double money);	
public Account withdrawlamount(Long accountno, Double money);
public String deleteAccount(Long accountno);

 
}
