package com.example;

import java.util.Date;

import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class TrackerClass {
	
	@Before("execution (* com.example.MyController.*(..))")
	public void m1() {
		System.out.println("Logic for sending SMS alert!");
	}

	@After("execution (* com.example.MyController.*(..))")
	public void m2() {
		System.out.println("The API was called on: " + new Date());
	}
}
