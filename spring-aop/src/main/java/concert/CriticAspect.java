package concert;

import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class CriticAspect {

    private CriticismEngine criticismEngine;

    public void setCriticismEngine(CriticismEngine criticismEngine) {
        this.criticismEngine = criticismEngine;
    }

    @Pointcut("execution(* concert.Performance.perform(..))")
    public void performance() {
    }

    @AfterReturning("performance()")
    public void critique() {
        System.out.println(criticismEngine.getCriticism());
    }
}