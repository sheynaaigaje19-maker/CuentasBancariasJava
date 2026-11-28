package Principal;

import Entidad.*;
import java.util.Scanner;

public class App2 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        titular_cmpo titular = new titular_cmpo(
                "Maria Lopez", "1234567890");

        Cuenta cuenta1 = new corriente(
                1001, 500, titular, 200);

        Cuenta cuenta2 = new ahorros(
                1002, 1000, titular, 0.05f);

        int opcion;

        do {
            System.out.println("\n===== SISTEMA BANCARIO =====");
            System.out.println("1. Consultar cuentas");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Calcular intereses");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = teclado.nextInt();

            try {

                switch (opcion) {

                    case 1:
                        System.out.println("\n" + cuenta1);
                        System.out.println(cuenta2);
                        break;

                    case 2:
                        System.out.println("1. Cuenta corriente");
                        System.out.println("2. Cuenta de ahorros");
                        int tipoDeposito = teclado.nextInt();

                        System.out.print("Ingrese el valor: ");
                        float deposito = teclado.nextFloat();

                        if (tipoDeposito == 1) {
                            cuenta1.depositar(deposito);
                        } else if (tipoDeposito == 2) {
                            cuenta2.depositar(deposito);
                        } else {
                            System.out.println("Cuenta no valida");
                        }
                        break;

                    case 3:
                        System.out.println("1. Cuenta corriente");
                        System.out.println("2. Cuenta de ahorros");
                        int tipoRetiro = teclado.nextInt();

                        System.out.print("Ingrese el valor: ");
                        float retiro = teclado.nextFloat();

                        if (tipoRetiro == 1) {
                            cuenta1.retirar(retiro);
                        } else if (tipoRetiro == 2) {
                            cuenta2.retirar(retiro);
                        } else {
                            System.out.println("Cuenta no valida");
                        }
                        break;

                    case 4:
                        cuenta2.CalcularPorcentaje();
                        break;

                    case 5:
                        System.out.println("Gracias por utilizar el sistema");
                        break;

                    default:
                        System.out.println("Opcion incorrecta");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (opcion != 5);

        teclado.close();
    }
}