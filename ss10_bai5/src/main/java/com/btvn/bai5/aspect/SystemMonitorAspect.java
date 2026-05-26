package com.btvn.bai5.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class SystemMonitorAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* com.btvn.bai5.service.*.*(..))",
            throwing = "ex"
    )
    public void logSystemError(
            JoinPoint joinPoint,
            Exception ex
    ) {

        String requestId = MDC.get("requestId");

        String className =
                joinPoint.getSignature()
                        .getDeclaringTypeName();

        String methodName =
                joinPoint.getSignature()
                        .getName();

        log.error(
                "[{}] - [{}.{}] - Error: {}",
                requestId,
                className,
                methodName,
                ex.getMessage()
        );
    }
}