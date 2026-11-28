package Entidad;

public abstract class Cuenta {

    private int num_cuenta;
    private float saldo;
    private titular_cmpo tit;

    public Cuenta(int num_cuenta, float saldo, titular_cmpo tit) {
        this.num_cuenta = num_cuenta;
        this.saldo = saldo;
        this.tit = tit;
    }

    public Cuenta() {
        this.num_cuenta = 0;
        this.saldo = 0;
        this.tit = new titular_cmpo();
    }

    public abstract void CalcularPorcentaje();

    public int getNum_cuenta() {
        return num_cuenta;
    }

    public void setNum_cuenta(int num_cuenta) {
        this.num_cuenta = num_cuenta;
    }

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public titular_cmpo getTit() {
        return tit;
    }

    public void setTit(titular_cmpo tit) {
        this.tit = tit;
    }

    public void depositar(float cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero");
        }

        saldo += cantidad;
    }

    public void retirar(float cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                "La cantidad debe ser mayor que cero");
        }

        if (cantidad > saldo) {
            throw new IllegalArgumentException(
                "Saldo insuficiente");
        }

        saldo -= cantidad;
    }
}