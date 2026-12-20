package com.paragcode.aopdemo.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyDemoLoggingAspect {
	// this is where we add all our released advice for logging

	// let's start with an @Before advice
	@Before("execution(* com.paragcode.aopdemo.dao.*.*(..))") // pointcut expression
	public void beforeAddAccountAdvice() {
		System.out.println("\n=====>>>> Executing @Before advice on addAccount()");
	}


}
