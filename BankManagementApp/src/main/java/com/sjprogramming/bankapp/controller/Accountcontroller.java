package com.sjprogramming.bankapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sjprogramming.bankapp.entity.Account;
import com.sjprogramming.bankapp.service.Accountservice;
@RestController
@RequestMapping("/accoun")
public class Accountcontroller {
	@Autowired
	Accountservice aws;
	
	@PostMapping("/creat")
public Account createaccount(@RequestBody Account account) {
	return aws.ctreateaccount(account);
	
}
	@GetMapping("/ug/{accountno}")
public Account getaccountbyaccountnumber(@PathVariable Long accountno) {
	return aws.getaccountbyaccountno(accountno);
	
}
	@GetMapping("/getall")
public List<Account>getallaccounts(){
	return aws.getallaccounts();
	
}
	@PutMapping("/deposit/{accountno}/{money}")	
public Account depositmoney(@PathVariable Long accountno, @PathVariable Double money) {
	return aws.depositmoney(accountno, money);
	
}
	@PutMapping("/withdraw/{accountno}/{money}")
	public Account withdrawlamount(@PathVariable Long accountno, @PathVariable Double money) {
		return aws.withdrawlamount(accountno, money);
		
	}
	 
	@DeleteMapping("/delete/{accountno}")
	public String deleteAccount(@PathVariable Long accountno) {
	    return aws.deleteAccount(accountno);
	}

}
