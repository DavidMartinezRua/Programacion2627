
public class Feiticeiro extends Guerreiro {
    private int poder;

    public Feiticeiro(String nome, int saude, int posicion, int poder) {
        //Completar
        super(nome, saude, posicion);
        this.poder = poder;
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
        inimigo.setSaude(inimigo.getSaude() - getPoder());
    }

    @Override
    public String toString() {
        //Completar
        return getClass().toString().replace("class", "").trim() + " [nome=" + getNome() + ", saude=" + getSaude() + ", posicion=" + getPosicion() + ", poder=" + getPoder() + "]";
    }
}
