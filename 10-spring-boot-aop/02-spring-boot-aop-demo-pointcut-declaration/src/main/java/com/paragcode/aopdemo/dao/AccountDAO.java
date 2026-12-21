package com.paragcode.aopdemo.dao;

import com.paragcode.aopdemo.Account;

import java.util.List;

public interface AccountDAO {
	List<Account> findAccounts();

	List<Account> findAccounts(boolean tripWire);

	void addAccount(Account theAccount, boolean vipFlag);

	boolean doWork();

	String getName();

	void setName(String name);

	String getServiceCode();

	void setServiceCode(String serviceCode);

	// add a new method: findAccounts()
}
