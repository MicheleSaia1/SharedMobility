package model;

import java.util.Objects;

public class Noleggio {
    private int id;
    private Utente utente;   // <--- Il tipo è la tua classe Utente
    private Veicolo veicolo; // <--- Il tipo è la tua classe Veicolo
    private int oraInizio;
    private int oraFine;
    private double costoTotale;

    // Anche qui passi direttamente gli oggetti Utente e Veicolo come parametri
    public Noleggio(int id, Utente utente, Veicolo veicolo) {
        this.id = id;
        this.utente = utente;
        this.veicolo = veicolo;
        this.oraInizio = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public Veicolo getVeicolo() {
        return veicolo;
    }

    public void setVeicolo(Veicolo veicolo) {
        this.veicolo = veicolo;
    }

    public int getOraInizio() {
        return oraInizio;
    }

    public void setOraInizio(int oraInizio) {
        this.oraInizio = oraInizio;
    }

    public int getOraFine() {
        return oraFine;
    }

    public void setOraFine(int oraFine) {
        this.oraFine = oraFine;
    }

    public double getCostoTotale() {
        return costoTotale;
    }

    public void setCostoTotale(double costoTotale) {
        this.costoTotale = costoTotale;
    }

    @Override
    public String toString() {
        return "Noleggio{" +
                "id=" + id +
                ", utente=" + utente +
                ", veicolo=" + veicolo +
                ", oraInizio=" + oraInizio +
                ", oraFine=" + oraFine +
                ", costoTotale=" + costoTotale +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Noleggio noleggio = (Noleggio) o;
        return id == noleggio.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}