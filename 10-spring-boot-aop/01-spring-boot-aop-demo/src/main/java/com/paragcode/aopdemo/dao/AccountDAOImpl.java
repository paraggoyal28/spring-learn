package com.paragcode.aopdemo.dao;

import com.paragcode.aopdemo.Account;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDAOImpl implements AccountDAO {

	@Override
	public void addAccount(Account theAccount, boolean isVip) {
    	System.out.println(getClass() + " : Doing my DB work: adding an account");
	}

	@Override
	public boolean doWork() {
		System.out.println(getClass() + " : doWork()");
		return false;
	}
}
