
public class Feiticeiro extends Guerreiro {
	private int poder;
	
	public Feiticeiro(String nome, int saude, int posicion, int poder) {
		//Completar
		super(nome, saude, posicion);
	}

	public int getPoder() {
		return poder;
	}

	public void setPoder(int poder) {
		this.poder = poder;
	}

	@Override
	public void atacar(Guerreiro inimigo) {
		//Completar
	}

	@Override
	public String toString() {
		//Completar
		return getNome() + "[ saude: "+ getSaude() +"\t]";
	}
}
