package com.sjprogramming.bankapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Account {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long accountno;
	@Column
private String name;
	@Column
private Double accountbalance;
	public Long getAccountno() {
		return accountno;
	}
	public void setAccountno(Long accountno) {
		this.accountno = accountno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getAccountbalance() {
		return accountbalance;
	}
	public void setAccountbalance(Double accountbalance) {
		this.accountbalance = accountbalance;
	}
	public Account(Long accountno, String name, Double accountbalance) {
		super();
		this.accountno = accountno;
		this.name = name;
		this.accountbalance = accountbalance;
	}
	public Account() {
		super();
	}
	@Override
	public String toString() {
		return "Account [accountno=" + accountno + ", name=" + name + ", accountbalance=" + accountbalance + "]";
	}
	
}
