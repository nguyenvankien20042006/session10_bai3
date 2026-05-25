package com.example.bai3.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class ServiceAspect {
    @Around("execution(* com.example.bai3.service.*.*(..))")
    public Object aroundService(ProceedingJoinPoint joinPoint) throws Throwable {
        Long start = System.currentTimeMillis();
        joinPoint.proceed();
        Long end = System.currentTimeMillis();
        log.info("{} chạy hết {}s", joinPoint.getSignature(), (end - start) / 1000.0);
        return null;
    }
}
