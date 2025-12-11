package talleraop.Singleton;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class SingletonChefAspect {

    private static Chef instanciaChef;

    @Pointcut("call(talleraop.Singleton.Chef.new(..))")
    public void crearChef() {}

    @Around("crearChef()")
    public Object aroundCrearChef(ProceedingJoinPoint pjp) throws Throwable {

        if (instanciaChef == null) {

            System.out.println("Creando la unica instancia de Chef");

            instanciaChef = (Chef) pjp.proceed();
            instanciaChef.setNombre("Gordon Ramsay");
            instanciaChef.setExperiencia(25);

        } else {
            System.out.println("Ya existe un Chef. Retornando la instancia existente.");
        }

        return instanciaChef;
    }
}
