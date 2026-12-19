package concert;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class Audience {
	@Pointcut("execution(** concert.Performance.perform(..))")
	public void performance() {
	}

//
//	@Before("perform()")
//	public void silenceCellPhones() {
//		System.out.println("Audience please silenece off your phones");
//	}
//
//	@Before("perform()")
//	public void takeSeats() {
//		System.out.println("Audience please take your seats");
//	}
//
//	@AfterReturning("perform()")
//	public void applauses() {
//		System.out.println("Audience clapping for the performer");
//	}
//
//	@AfterThrowing("perform()")
//	public void demandRefund() {
//		System.out.println("Return the money");
//	}

//	@Around("performance()")
//	public void watchPerformance(ProceedingJoinPoint jp) {
//		try {
//			System.out.println("Silencing cell phones");
//			System.out.println("Taking seats");
//			jp.proceed();
//			System.out.println("CLAP CLAP CLAP!!");
//		} catch (Throwable e) {
//			System.out.println("Demanding a refund");
//		}
//	}
}

