package model;

public class Furgoncino extends Veicolo {
    private String targa;
    private int livelloCarburante;
    private String tipoPatente;

    public Furgoncino (int id, String posizione , double tariffa, String targa, int livelloCarburante){
        super(id, posizione, tariffa);
        this.targa=targa;
        this.livelloCarburante=livelloCarburante;
        this.tipoPatente="D";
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

    @Override
    public String getPatenteRichiesta() {
        return this.tipoPatente;
    }

    @Override
    public boolean richiedeCasco() {
        return false;
    }
}
