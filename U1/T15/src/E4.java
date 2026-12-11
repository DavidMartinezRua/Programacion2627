import java.util.Scanner;

public class E4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numero = 1;
        String total = "";

        do {
            System.out.println("Introduce un número (0 para salir.)");
            numero = scanner.nextInt();
            total = total.replace(total,total+numero+ " ");
            System.out.println(total);
        }while (numero != 0);
        System.out.println("Fin del programa.");
    }
}
