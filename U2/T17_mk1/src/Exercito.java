import java.util.Random;

public class Exercito implements Loita {
    private String nome;
    private Guerreiro[] guerreiros;

    public Exercito(String nome) {
        //Completar
        this.nome = nome;
        this.guerreiros = new Guerreiro[100];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Guerreiro[] getGuerreiros() {
        return guerreiros;
    }

    public void setGuerreiros(Guerreiro[] guerreiros) {
        this.guerreiros = guerreiros;
    }


    public void engadirGuerreiro(Guerreiro g) {
        //Completar
        boolean añadido = false;
        int contador = 0;

        while (!añadido && contador < guerreiros.length) {
            if (guerreiros[contador] == null) {
                guerreiros[contador] = g;
                añadido = true;
            }
            contador++;
        }
    }

	/*public void mk1(Guerreiro g) {
		boolean añadido = false;
		int contador = 0;
		//Completar
		do {
			if (guerreiros[contador] == null){
				guerreiros[contador] = g;
				añadido = true;
			}
			contador++;
		}while (!añadido || contador < guerreiros.length);
	}*/

    public void lanzarAtaque(Exercito outroExercito) {
        //Completar
        Random random = new Random();
        int contador = 0;

        for (int i = 0; i < outroExercito.guerreiros.length; i++) {
            if (outroExercito.guerreiros[i] != null) {
                contador++;
            }
        }

        Guerreiro[] posicionValida = new Guerreiro[contador];
        contador = 0;

        for (int i = 0; i < outroExercito.guerreiros.length; i++) {
            if (outroExercito.guerreiros[i] != null) {
                posicionValida[contador] = outroExercito.guerreiros[i];
                contador++;
            }
        }

        for (int i = 0; i < guerreiros.length; i++) {
            if (guerreiros[i] != null) {
                guerreiros[i].atacar(posicionValida[random.nextInt(0, posicionValida.length)]);
            }
        }

        outroExercito.guerreiros = posicionValida;
    }

    public void desprazar() {
        //Completar
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < guerreiros.length; i++) {
            if (guerreiros[i] != null) {
                sb.append(guerreiros[i].toString());
                sb.append("\n");
            }
        }

        return sb.toString();
    }
}
