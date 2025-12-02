package com.yin4learn.myfirstsp4app.config;

import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Before;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.yin4learn.myfirstsp4app.service.StudentService.*(..))")
    public void logMethodCall(JoinPoint jp) {
        log.info("Method Called "+jp.getSignature().getName());
    }

    // @After("execution (* com.yin4learn.myfirstsp4ap.service.JobService.getJob(..)) || execution(* com.yin4learn.myfirstsp4ap.service.JobService.updateJob(..))")

    // @AfterThrowing("execution (* com.yin4learn.myfirstsp4ap.service.JobService.getJob(..)) || execution(* com.yin4learn.myfirstsp4ap.service.JobService.updateJob(..))")

    // @AfterReturning("execution (* com.yin4learn.myfirstsp4ap.service.JobService.getJob(..)) || execution(* com.yin4learn.myfirstsp4ap.service.JobService.updateJob(..))")
}
