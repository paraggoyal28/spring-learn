package com.paragcode.aopdemo.dao;

import com.paragcode.aopdemo.Account;

public interface AccountDAO {
	void addAccount(Account theAccount, boolean vipFlag);

	boolean doWork();
}
