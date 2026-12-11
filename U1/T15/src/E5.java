public class E5 {
    public static void main(String[] args) {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};

        int MAX = Integer.MIN_VALUE;

        for (int i = 0; i < produtos.length; i++) {
            if (cantidades[i] >= MAX){
                MAX = cantidades[i];
            }
        }
        System.out.println("Productos con mais unidades");
        for (int i = 0; i < produtos.length; i++) {
            if (cantidades[i] == MAX){
                System.out.println(produtos[i] + ": " + cantidades[i] + " unidades.");
            }
        }


    }
}
