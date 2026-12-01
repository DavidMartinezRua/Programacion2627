
public class Exercito implements Loita{
	private String nome;
	private Guerreiro [] guerreiros;
	
	public Exercito(String nome) {
		//Completar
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
	}
	
	public void lanzarAtaque(Exercito outroExercito) {
		//Completar
	}
	
	public void desprazar() {
		//Completar
	}

	@Override
	public String toString() {
		//Completar
	}
}
