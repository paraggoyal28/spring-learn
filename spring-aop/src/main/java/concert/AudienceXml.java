package concert;

import org.aspectj.lang.ProceedingJoinPoint;

public class AudienceXml {

//	public void silenceCellPhones() {
//		System.out.println("Audience please silenece off your phones");
//	}
//
//	public void takeSeats() {
//		System.out.println("Audience please take your seats");
//	}
//
//	public void applauses() {
//		System.out.println("Audience clapping for the performer");
//	}
//
//	public void demandRefund() {
//		System.out.println("Return the money");
//	}

	public void watchPerformance(ProceedingJoinPoint jp) {
		try {
			System.out.println("Silencing cell phones");
			System.out.println("Taking seats");
			jp.proceed();
			System.out.println("CLAP CLAP CLAP!!!");
		} catch (Throwable e) {
			 System.out.println("Demanding a refund!");
		}
	}
}
