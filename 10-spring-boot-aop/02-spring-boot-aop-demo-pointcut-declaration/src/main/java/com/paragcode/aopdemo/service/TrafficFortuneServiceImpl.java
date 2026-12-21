package com.paragcode.aopdemo.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class TrafficFortuneServiceImpl implements TrafficFortuneService {

	@Override
	public String getFortune(boolean tripWire) {
		if (tripWire) {
			throw new RuntimeException("Major accident! Highway is closed.");
		}

		return getFortune();
	}

	@Override
	public String getFortune() {
		try {
			// simulate a delay
			TimeUnit.SECONDS.sleep(5);

		} catch (InterruptedException interruptedException) {
			Thread.currentThread().interrupt();
		}

		// return a fortune
		return "Expect heavy traffic this morning";
	}
}
