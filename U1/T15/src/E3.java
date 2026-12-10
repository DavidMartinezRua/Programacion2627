import java.util.Scanner;

public class E3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int xogadores = 0, partidos = 0, contador = 0, goles = 0;

        System.out.println("Introduce número de xogadores: ");
        xogadores = teclado.nextInt();
        System.out.println("Introduce número de partidos: ");
        partidos = teclado.nextInt();

        int[][] datos = new int[xogadores][partidos];

        System.out.println("Introduce o número de goles de cada xogador");
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                System.out.println("Xogador " + (i + 1) + ", Partido " + (j + 1) + ":");
                contador = teclado.nextInt();
                goles = goles + contador;
            }
        }
        System.out.println("Total de goles: " + goles);
    }
}
