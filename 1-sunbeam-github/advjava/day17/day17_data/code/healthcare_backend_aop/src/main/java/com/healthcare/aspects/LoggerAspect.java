package com.healthcare.aspects;

import java.time.LocalDateTime;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Aspect //to declare a class containing - recurring logic
@Component //to declare a spring bean
@Slf4j
public class LoggerAspect {
//add before advice - to intercept any method call , to rest controller
	@After("execution (* com.healthcare.controller.*.*(..))")
	public void logIncomingRequest(JoinPoint joinPoint)
	{
		log.info("**********Logging at {}----- {}",LocalDateTime.now(), joinPoint);//joinPoint.toString - complete method info
	}
}
