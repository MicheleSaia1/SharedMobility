package model;

import java.util.Objects;

abstract public class Veicolo {
    private boolean disponibile;
    private int id;
    private String posizione;
    private double  tariffa;

    public Veicolo(int id, String posizione,double tariffa){
        this.id=id;
        this.posizione=posizione;
        this.disponibile=true;
        this.tariffa=tariffa;
    }
    public boolean richiedeCasco(){
        return false;
    }

    public String getPatenteRichiesta(){
        return null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPosizione() {
        return posizione;
    }

    public void setPosizione(String posizione) {
        this.posizione = posizione;
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    public double getTariffa() {
        return tariffa;
    }

    public void setTariffa(double tariffa) {
        this.tariffa = tariffa;
    }

    @Override
    public String toString() {
        return "Veicolo{" +
                "id=" + id +
                ", posizione='" + posizione + '\'' +
                ", disponibile=" + disponibile +
                ", tariffa=" + tariffa +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Veicolo veicolo = (Veicolo) o;
        return id == veicolo.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
