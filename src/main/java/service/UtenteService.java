package service;

import model.Utente;
import model.Veicolo;

import java.util.ArrayList;
import java.util.List;

import static database.Database.utenti;
import static database.Database.veicoli;

public class UtenteService {

    public boolean registraNuovoUtente(Utente nuovoUtente) {

        for (Utente u : utenti) {
            if (u.getCodiceFiscale().equals(nuovoUtente.getCodiceFiscale())) {
                return false;

            }
        }
        return utenti.add(nuovoUtente);


    }


    public boolean ricaricaCredito(int idUtente, double cash) {

        for (Utente u : utenti) {
            if (u.getId() == idUtente) {
                u.aggiungiCredito(cash);
                return true;
            }
        }
        return false;
    }


    public Utente cercaPerId(int idUtente) {
        for (Utente u : utenti) {
            if (u.getId() == idUtente) {
                return u;
            }
        }
        return null;


    }

}