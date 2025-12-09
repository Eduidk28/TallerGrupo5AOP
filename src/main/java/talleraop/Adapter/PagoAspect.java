/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package talleraop.Adapter;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Pointcut;

/**
 *
 * @author HP
 */
@Aspect
public class PagoAspect {

    @Pointcut("execution(* talleraop.Adapter.AdaptadorCajaRegistradora.pagoEn*(..))")
    public void pagosInternacionales() {}

    @Before("pagosInternacionales()")
    public void antesDelPago(JoinPoint jp) {
        System.out.println("Antes de procesar pago: " + jp.getSignature().getName());
    }

    @After("pagosInternacionales()")
    public void despuesDelPago(JoinPoint jp) {
        System.out.println("Despues de procesar pago: " + jp.getSignature().getName());
    }
}
