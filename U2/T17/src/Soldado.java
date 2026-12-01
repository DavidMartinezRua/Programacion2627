
public class Soldado extends Guerreiro {
	private Arma arma;

	public Soldado(String nome, int saude, int posicion, Arma arma) {
		//Completar
	}

	public Arma getArma() {
		return arma;
	}


	public void setArma(Arma arma) {
		this.arma = arma;
	}

	@Override
	public void atacar(Guerreiro inimigo) {
		//Completar
	}

	@Override
	public String toString() {
		//Completar
	}
}
