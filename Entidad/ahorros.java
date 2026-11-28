package Entidad;

public class ahorros extends Cuenta {

    private float interes;

    public ahorros() {
        super();
        this.interes = 0.05f;
    }

    public ahorros(int num_cuenta, float saldo,
            titular_cmpo tit, float interes) {

        super(num_cuenta, saldo, tit);
        this.interes = interes;
    }

    public float getInteres() {
        return interes;
    }

    public void setInteres(float interes) {
        this.interes = interes;
    }

    @Override
    public void CalcularPorcentaje() {
        float ganancia = getSaldo() * interes;
        setSaldo(getSaldo() + ganancia);

        System.out.println("Interes generado: " + ganancia);
    }

    @Override
    public String toString() {
        return "Cuenta de ahorros: " + getNum_cuenta()
                + " - Saldo: " + getSaldo()
                + " - Interes: " + (interes * 100) + "%";
    }
}