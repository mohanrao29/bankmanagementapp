package com.sjprogramming.bankapp.service;

 
 

 

 
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sjprogramming.bankapp.entity.Account;
import com.sjprogramming.bankapp.repo.Accountrepository;
@Service

public class Accountserviceimpl implements Accountservice {
	@Autowired
Accountrepository repo;
	@Override
	public Account ctreateaccount(Account account) {
		 
		return repo.save(account);
	}
	@Override
	public Account getaccountbyaccountno(Long accountno) {
		  
		return repo.findById(accountno).orElse(null);
	}
	@Override
	public List<Account> getallaccounts() {
		 
		return repo.findAll();
	}
	@Override
	public Account depositmoney(Long accountno, Double money) {
		 Account acc = repo.findById(accountno).orElseThrow();
		    acc.setAccountbalance(acc.getAccountbalance() + money);
		    
		    return repo.save(acc);
	}
	public Account withdrawlamount(Long accountno, Double money) {
		// 1. Find account by account number
	    Account acc = repo.findById(accountno).orElseThrow();

	    // 2. Check if balance is enough
	    if (acc.getAccountbalance() >= money) {
	        // 3. Subtract amount
	        acc.setAccountbalance(acc.getAccountbalance() - money);
	    } else {
	        // 4. Not enough balance
	        throw new RuntimeException("Insufficient Balance");
	    }
		
		
		
		return repo.save(acc);
		
	}
	public String deleteAccount(Long accountno) {
		Optional<Account> acc = repo.findById(accountno);
	    if (acc.isEmpty()) {
	        throw new RuntimeException("Account not found");
	    } else {
	        repo.deleteById(accountno);
		
		return "Account deleted successfully";
		
	}

	}
}


