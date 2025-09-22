package Prac3;

import java.util.Random;
import java.util.Scanner;
class JuegoAdivinaNumero extends Juego {
    private int numeroAAdivinar;

    public JuegoAdivinaNumero(int numeroDeVidas) {
        super(numeroDeVidas);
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