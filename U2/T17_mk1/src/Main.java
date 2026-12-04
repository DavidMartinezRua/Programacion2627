
public class Main {

	public static void main(String[] args) {

		Exercito exercitoNorte = new Exercito("Exercito do Norte");
		Exercito exercitoPoñente = new Exercito("Exercito de Poñente");
		
		Arma espada = new Arma("Espada", 10);
		Arma lanza = new Arma("Lanza", 15);
		Arma daga = new Arma("Daga", 5);
		
		Soldado s1 = new Soldado("Soldado 1", 100, 1, espada);
		Soldado s2 = new Soldado("Soldado 2", 100, 1, lanza);
		Soldado s3 = new Soldado("Soldado 3", 100, 2, daga);
		Soldado s4 = new Soldado("Soldado 4", 100, 1, espada);
		Soldado s5 = new Soldado("Soldado 5", 100, 1, lanza);
		Soldado s6 = new Soldado("Soldado 6", 100, 2, daga);
		
		Feiticeiro f1 = new Feiticeiro("Feiticeiro 1", 100, 1, 20);
		Feiticeiro f2 = new Feiticeiro("Feiticeiro 2", 100, 2, 25);
		
		
		exercitoNorte.engadirGuerreiro(s1);
		exercitoNorte.engadirGuerreiro(s2);
		exercitoNorte.engadirGuerreiro(s3);
		exercitoNorte.engadirGuerreiro(f1);

		exercitoPoñente.engadirGuerreiro(s4);
		exercitoPoñente.engadirGuerreiro(s5);
		exercitoPoñente.engadirGuerreiro(s6);
		exercitoPoñente.engadirGuerreiro(f2);

		System.out.println(exercitoNorte);
		System.out.println(exercitoPoñente);
		
		exercitoNorte.lanzarAtaque(exercitoPoñente);

		System.out.println(exercitoPoñente);
	}

}
