package com.paragcode.aopdemo.aspect;

import com.paragcode.aopdemo.Account;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
@Order(2)
public class MyDemoLoggingAspect {

	@Around("execution(* com.paragcode.aopdemo.service.*.getFortune(..))")
	public Object aroundGetFortune(
			ProceedingJoinPoint theProceedingJoinPoint
	) throws Throwable {

		// print out method we are advising on
		String method = theProceedingJoinPoint.getSignature().toShortString();
		System.out.println("\n ======> Executing @Around on method: " + method);

		// get begin timestamp
		long begin = System.nanoTime();

		// now, let's assume the methpd
		Object result = null;

		try {
			result = theProceedingJoinPoint.proceed();
		} catch (Exception exc) {
			// log the exception
			System.out.println(exc.getMessage());

			// give a user a custom message
			result = "Major accident! But no worries, your private AOP helicopter is on the way";
		}
		// get end timestamp
		long end = System.nanoTime();

		// compute duration and display it!
		long duration = end - begin;

		System.out.println("\n===== Duration: " + duration + " nano seconds.");

		return result;
	}


	@After("execution(* com.paragcode.aopdemo.dao.AccountDAO.findAccounts(..))")
	public void afterFinallyFindAccountsAdvice(JoinPoint theJoinPoint) {
		String method = theJoinPoint.getSignature().toShortString();
		System.out.println("\n=====> Executing @After (finally) on method: " + method);

	}


	@AfterThrowing(
			pointcut = "execution(* com.paragcode.aopdemo.dao.AccountDAO.findAccounts(..))",
			throwing = "theExc")
	public void afterThrowingFindAccountAdvice(
			JoinPoint theJoinPoint,
			Throwable theExc) {
		// print out which method we are advising on
		String method = theJoinPoint.getSignature().toShortString();
		System.out.println("\n=====> Executing AfterThrowing on method: " + method);

		// log the exception
		System.out.println("\n=====> The exception is: " + theExc);


	}


	// add a new advice for @AfterReturning on the findAccounts method
	@AfterReturning(
			pointcut = "execution(* com.paragcode.aopdemo.dao.AccountDAO.findAccounts(..))",
			returning = "result"
	)
	public void afterReturningFindAccountsAdvice(JoinPoint theJoinPoint, List<Account> result) {

		// print out which method we are advising on
		String method = theJoinPoint.getSignature().toShortString();
		System.out.println("\n=====> Executing AfterReturning on method: " + method);

		// print out the results of the method call
		System.out.println("\n=====> result is: " + result);

		// let's post-process the data ... let's modify it :-)

		// convert the account names to uppercase
		convertAccountNamesToUpperCase(result);

		System.out.println("\n=====> result is: " + result);

	}

	private void convertAccountNamesToUpperCase(List<Account> result) {

		// loop through accounts
		for (Account tempAccount: result) {
			// get uppercase version of name
			String theUpperName = tempAccount.getName().toUpperCase();

			// update the name on the account
			tempAccount.setName(theUpperName);

		}
	}


	@Before("com.paragcode.aopdemo.aspect.LuvAopExpressions.forDaoPackageNoGetterSetter()") // pointcut expression

	public void beforeAddAccountAdvice(JoinPoint theJoinPoint) {

		System.out.println("\n=====>>>> Executing @Before advice on addAccount()");

		// display the method signature
		MethodSignature methodSignature = (MethodSignature) theJoinPoint.getSignature();

		System.out.println("methodSignature: " + methodSignature);

		// display the method arguments

		// get the args
		Object[] args = theJoinPoint.getArgs();

		// loop through args
		for (Object tempArg: args) {
			System.out.println(tempArg);

			if (tempArg instanceof Account theAccount) {

				// downcast and print Account specific stuff

				System.out.println("account name: " + theAccount.getName());
				System.out.println("account level: " + theAccount.getLevel());

			}
		}

	}

}

