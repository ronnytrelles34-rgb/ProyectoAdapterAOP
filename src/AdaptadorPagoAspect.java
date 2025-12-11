// AdaptadorPagoAspect.java
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.DeclareParents;

@Aspect
public class AdaptadorPagoAspect {
    
    // 1. Clase Interna para implementar la interfaz (ITD)
    // Usada como 'defaultImpl' para proveer la lógica del método de la interfaz.
    public static class AdaptadorPagoImpl implements IPago {
        
        // Se inyecta una referencia a la instancia de APITarjetaCredito
        // El weaver de AspectJ inyecta este campo durante el weaving.
        public APITarjetaCredito apiTarjeta; 

        // El cuerpo del método 'procesarPago' que será inyectado en APITarjetaCredito
        @Override
        public void procesarPago(double monto, String moneda) {
            System.out.println("[Aspecto Adaptador - @Aspect] Adaptando llamada...");
            
            if (moneda.equalsIgnoreCase("USD")) {
                // Llama al método original a través de la instancia inyectada
                this.apiTarjeta.cobrarEnDolares(monto); 
            } else if (moneda.equalsIgnoreCase("EUR")) {
                this.apiTarjeta.cobrarEnEuros(monto);
            } else {
                System.out.println("[Aspecto Adaptador] Moneda '" + moneda + "' no soportada.");
            }
        }
        
        
    }

    // 2. Declaración Inter-tipo (ITD) con Anotaciones
    
    @DeclareParents(
        value = "APITarjetaCredito",  // Target: La clase que ganará la interfaz
        defaultImpl = AdaptadorPagoImpl.class // La clase que contiene la implementación de los métodos
    )
    public static IPago introduccion; 
}