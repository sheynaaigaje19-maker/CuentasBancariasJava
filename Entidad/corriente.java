package Entidad;

public class corriente extends Cuenta {

    private float sobregiro;

    public corriente() {
        super();
        this.sobregiro = 0;
    }

    public corriente(int num_cuenta, float saldo,
            titular_cmpo tit, float sobregiro) {

        super(num_cuenta, saldo, tit);
        this.sobregiro = sobregiro;
    }

    public float getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(float sobregiro) {
        this.sobregiro = sobregiro;
    }

    @Override
    public void CalcularPorcentaje() {
        System.out.println("Cuenta corriente sin intereses.");
    }

    @Override
    public String toString() {
        return "Cuenta corriente: " + getNum_cuenta()
                + " - Saldo: " + getSaldo()
                + " - Sobregiro: " + sobregiro;
    }
}