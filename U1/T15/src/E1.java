public class E1 {
    public static void main(String[] args) {
        int dia = 0, ahorro = 0, total = 0;

        for (int i = 0; i < 30; i++) {
            dia++;
            ahorro = dia;
            total = total + ahorro;
            System.out.println("Día " + dia + ": " + ahorro + " €");
        }
        System.out.println("Total aforrado: " + total + " €");
    }
}
