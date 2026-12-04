
public class Soldado extends Guerreiro {
    private Arma arma;

    public Soldado(String nome, int saude, int posicion, Arma arma) {
        //Completar
        super(nome, saude, posicion);
        this.arma = arma;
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
        if (getPosicion() == inimigo.getPosicion()) {
            inimigo.setSaude(inimigo.getSaude() - getArma().getDano());
        }
    }

    @Override
    public String toString() {
        //Completar
        return getClass().toString().replace("class", "").trim() + " [nome=" + getNome() + ", saude=" + getSaude() + ", posicion=" + getPosicion() + ", arma=" + getArma() + "]";
    }
}
