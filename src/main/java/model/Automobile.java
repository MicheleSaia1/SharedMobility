package model;

public class Automobile extends Veicolo {
    private  String targa;
    private  int livelloCarburante;
    private  String tipoPatente;



    public Automobile (int id, String posizione , double tariffa, String targa, int livelloCarburante){
        super(id, posizione, tariffa);
        this.targa=targa;
        this.livelloCarburante=livelloCarburante;
        this.tipoPatente="B";



    }

    @Override
    public String getPatenteRichiesta() {
        return this.tipoPatente;
    }

    public String getTarga() {
        return targa;
    }

    public void setTarga(String targa) {
        this.targa = targa;
    }

    public int getLivelloCarburante() {
        return livelloCarburante;
    }

    public void setLivelloCarburante(int livelloCarburante) {
        this.livelloCarburante = livelloCarburante;
    }

    public String getTipoPatente() {
        return tipoPatente;
    }

    public void setTipoPatente(String tipoPatente) {
        this.tipoPatente = tipoPatente;
    }
}
