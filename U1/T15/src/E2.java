public class E2 {
    public static void main(String[] args) {
        int precio = 40, semana = 0, aforro = 0 , total = 0;

        while (total < precio){
            semana++;
            aforro = aforro + 3;
            total = total + aforro;

            System.out.println("Semana " + semana +": "+ aforro +" €");
        }

        System.out.println("Total aforrado: " + total + " €");
        System.out.println("O neno pode mercar o xoguete despois de "+ semana + " semanas.");
    }
}
