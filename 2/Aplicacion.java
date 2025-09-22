package Pract3;

public class Aplicacion {
    public static void main(String[] args) {
        JuegoAdivinaNumero juegoNormal = new JuegoAdivinaNumero(3);
        JuegoAdivinaPar juegoPar = new JuegoAdivinaPar(3);
        JuegoAdivinaImpar juegoImpar = new JuegoAdivinaImpar(3);

        System.out.println("\n--- JUEGO NORMAL ---");
        juegoNormal.juega();

        System.out.println("\n--- JUEGO PARES ---");
        juegoPar.juega();

        System.out.println("\n--- JUEGO IMPARES ---");
        juegoImpar.juega();
    }
}