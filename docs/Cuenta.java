public class Cuenta {
    private String titular;
    
    private int saldo;
    
    private int operaciones;
    
    public Cuenta(String nombreTitular, int elSaldo) {
        titular = nombreTitular;
        saldo = elSaldo;
        operaciones = 0;
    }
    
    public String getTitular() {
        return titular;
    }
    
    public int getSaldo() {
        return saldo;
    }
    
    public int getoperaciones() {
        return operaciones;
    }
    
    public void imprimirDetalles() {
        System.out.println("Titular: " + titular + ", Saldo: " + saldo + ", Operaciones: " + operaciones);
    }
    
    public void ingresarDinero ( int cantidad) {
        if (cantidad > 0) {
            saldo = saldo + cantidad;
            operaciones = operaciones + 1;
        } else {
            System.out.println("Operacion denegada");
        }
    }
    
    public void retirarDinero(int cantidad) {
        if (saldo > cantidad) {
            saldo = saldo - cantidad;
            operaciones = operaciones + 1;
        }
    }
}    