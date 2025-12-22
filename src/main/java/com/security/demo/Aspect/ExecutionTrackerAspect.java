package com.security.demo.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ExecutionTrackerAspect {
    @Around("@annotation(com.security.demo.Aspect.TrackExecution)")
    public Object ExecutionTracker(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - startTime;

        log.info("Execution time for {} in {} ms", joinPoint.getSignature().toString(), executionTime);

        return result;
    }
}
