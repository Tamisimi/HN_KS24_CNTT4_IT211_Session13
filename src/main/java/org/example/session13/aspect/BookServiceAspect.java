// aspect/BookServiceAspect.java
package org.example.session13.aspect;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class BookServiceAspect {

    @Before("execution(* org.example.session13.service.*.*(..))")
    public void beforeMethod() {
    }

    @AfterReturning(pointcut = "execution(* org.example.session13.service.*.*(..))")
    public void afterReturning() {
    }

    @AfterThrowing(pointcut = "execution(* org.example.session13.service.*.*(..))")
    public void afterThrowing() {
    }
}