package Pract3;

import java.util.Random;
import java.util.Scanner;
class JuegoAdivinaNumero extends Juego {
    protected int numeroAAdivinar;
    public JuegoAdivinaNumero(int numeroDeVidas) {
        super(numeroDeVidas);
    }
    public boolean validaNumero(int numero) {
        return numero >= 0 && numero <= 10;
    }
    public void juega() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        reiniciaPartida();
        numeroAAdivinar = rand.nextInt(11);
        System.out.println("=== Juego Adivina el Número ===");
        System.out.println("Adivina un número entre 0 y 10.");
        while (true) {
            System.out.print("Tu número: ");
            int intento = sc.nextInt();
            if (!validaNumero(intento)) {
                System.out.println("Número inválido, intenta de nuevo.");
                continue;
            }
            if (intento == numeroAAdivinar) {
                System.out.println("¡Acertaste!");
                actualizaRecord();
                break;
            } else {
                if (quitaVida()) {
                    if (intento < numeroAAdivinar) {
                        System.out.println("El número es mayor.");
                    } else {
                        System.out.println("El número es menor.");
                    }
                    System.out.println("Te quedan " + numeroDeVidas + " vidas.");
                } else {
                    System.out.println("Te quedaste sin vidas. Fin del juego.");
                    System.out.println("El número era: " + numeroAAdivinar);
                    break;
                }
            }
        }
    }
}