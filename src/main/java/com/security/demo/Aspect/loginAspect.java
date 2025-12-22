package com.security.demo.Aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Slf4j
@Component
public class loginAspect {
    @Pointcut("execution(* com.security.demo.Authentication.Controller..*(..))")
    public void controllerLogging() {
    }

    @Before("controllerLogging()")
    public void logBefore(JoinPoint joinPoint) {
        log.info("Entering method: {} with arguments: {}", joinPoint.getSignature().toShortString(), Arrays.toString(joinPoint.getArgs()));
    }

    @AfterReturning(pointcut = "controllerLogging()", returning = "returnValue")
    public void logAfterReturning(JoinPoint joinPoint, Object returnValue) {
        log.info("Exiting method: {} with return value: {}", joinPoint.getSignature().toShortString(), returnValue);
    }

    @AfterThrowing(pointcut = "controllerLogging()", throwing = "error")
    public void exceptionLogging(JoinPoint joinPoint, Throwable error) {
        log.error("Exception in method: {} with cause: {}", joinPoint.getSignature().toShortString(), error.getMessage());
    }
}
