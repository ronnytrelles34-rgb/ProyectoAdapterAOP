public class APITarjetaCredito {
    public void cobrarEnDolares(double monto) {
        System.out.println("AOP API: Cobrando $" + monto + " USD.");
    }
    
    public void cobrarEnEuros(double monto) {
        System.out.println("AOP API: Cobrando €" + monto + " EUR.");
    }
}
