package model;

import java.util.ArrayList;
import java.util.List;

public class Utente {
    private int id;
    private String nome;
    private String cognome;
    //TODO LOCALDATE per dataNascita
    private String dataNascita;
    private String codiceFiscale;
    private boolean casco;
    private List<String> patenti;
    private double credito;

    public Utente(int id, String nome, String cognome, String dataNascita, String codiceFiscale, boolean casco, List<String> patenti, double credito) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.codiceFiscale = codiceFiscale;
        this.casco = casco;
        // NullPointerException
        this.patenti = (patenti != null) ? patenti : new ArrayList<>();
        this.credito = credito;
    }

    public void aggiungiCredito(double cash){
        if(cash > 0){
            this.credito +=cash;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public String getDataNascita() {
        return dataNascita;
    }

    public void setDataNascita(String dataNascita) {
        this.dataNascita = dataNascita;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    public void setCodiceFiscale(String codiceFiscale) {
        this.codiceFiscale = codiceFiscale;
    }

    public boolean isCasco() {
        return casco;
    }

    public void setCasco(boolean casco) {
        this.casco = casco;
    }

    public List<String> getPatenti() {
        return patenti;
    }

    public void setPatenti(List<String> patenti) {
        this.patenti = patenti;
    }

    public double getCredito() {
        return credito;
    }

    public void setCredito(double credito) {
        this.credito = credito;
    }

    @Override
    public String toString() {
        return "Utente{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", dataNascita='" + dataNascita + '\'' +
                ", codiceFiscale='" + codiceFiscale + '\'' +
                ", casco=" + casco +
                ", patenti=" + patenti +
                ", credito=" + credito +
                '}';
    }
}
