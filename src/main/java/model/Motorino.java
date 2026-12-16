package model;

public class Motorino extends Veicolo {
    private String targa;
    private int livelloCarburante;
    private String tipoPatente;


    public Motorino (int id, String posizione , double tariffa, String targa, int livelloCarburante){
        super(id,posizione,tariffa);
        this.targa=targa;
        this.tipoPatente="patentino";
        this.livelloCarburante=livelloCarburante;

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
    public boolean richiedeCasco() {
        return true;
    }

    @Override
    public String getPatenteRichiesta() {
        return this.tipoPatente;
    }
}
