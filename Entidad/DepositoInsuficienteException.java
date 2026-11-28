package Entidad;

public class DepositoInsuficienteException extends Exception {

    public DepositoInsuficienteException(String mensaje) {
        super(mensaje);
    }
}