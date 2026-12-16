package service;

import database.Database;
import model.Utente;
import model.Veicolo;

import java.util.ArrayList;
import java.util.List;

import static database.Database.utenti;
import static database.Database.veicoli;

public class VeicoloService {

    public List<Veicolo> cercaVeicoliDisponibili(){
       List<Veicolo> disponibili=new ArrayList<>();

       for (Veicolo v : veicoli){
           if (v.isDisponibile()){
               disponibili.add(v);
           }

       }
       return disponibili;
    }


    public boolean aggiungiVeicolo(Veicolo nuovoVeicolo) {

        for (Veicolo v : veicoli) {
            if (v.getId()== nuovoVeicolo.getId()) {
                return false;

            }
        }
        return veicoli.add(nuovoVeicolo);


    }

    public Veicolo cercaPerId(int idVeicolo) {
        for (Veicolo v : veicoli) {
            if (v.getId() == idVeicolo) {
                return v;
            }
        }
        return null;
    }


}
