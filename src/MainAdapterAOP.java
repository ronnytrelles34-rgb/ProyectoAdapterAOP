// Cliente.java
public class MainAdapterAOP {
    public static void main(String[] args) {
        
        // 1. Instanciar la clase original, incompatible.
        APITarjetaCredito api = new APITarjetaCredito();
        
        // 2. Usarla a través de la interfaz IPago.
        // El casting es posible gracias a @DeclareParents en el Aspecto.
        IPago adaptadorTransparente = (IPago) api; 
        
        System.out.println("--- Prueba de Pago usando @Aspect ITD ---");
        
        System.out.println("Pago 1: USD");
        adaptadorTransparente.procesarPago(75.50, "USD");

        System.out.println("\nPago 2: EUR");
        adaptadorTransparente.procesarPago(99.00, "EUR");
        
        System.out.println("\nPago 3: CLP (No Soportada)");
        adaptadorTransparente.procesarPago(100.00, "CLP");
    }
}