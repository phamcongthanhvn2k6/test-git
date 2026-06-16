package com.example.demominiprojecthackathongontap.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
        import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    // @Before: Log tên method trước khi chạy trong Controller
    @Before("execution(* com.example.demominiprojecthackathongontap.controller.*.*(..))")
    public void logBeforeControllerMethod(JoinPoint joinPoint) {
        log.info("Executing method: {}", joinPoint.getSignature().getName());
    }

    // @AfterReturning: Log kết quả trả về của Service
    @AfterReturning(pointcut = "execution(* com.example.demominiprojecthackathongontap.service.*.*(..))", returning = "result")
    public void logAfterReturningServiceMethod(JoinPoint joinPoint, Object result) {
        if (result != null) {
            log.info("Method {} returned: {}", joinPoint.getSignature().getName(), result.toString());
        }
    }

    // @Around: Đo lường và log thời gian thực thi của Controller
    @Around("execution(* com.example.demominiprojecthackathongontap.controller.*.*(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object proceed = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;
        log.info("Method {} executed in {} ms", joinPoint.getSignature().getName(), executionTime);
        return proceed;
    }
}