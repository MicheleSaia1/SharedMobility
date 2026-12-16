package service;

import database.Database;
import model.Noleggio;
import model.Utente;
import model.Veicolo;

public class NoleggioService {
    public static final int minTempoAffitto = 5;

    private UtenteService utenteService = new UtenteService();
    private VeicoloService veicoloService = new VeicoloService();
    private int contatoreIdNoleggio = 1;



    public Noleggio affittaVeicolo (int idUtente, int idVeicolo, int oraInizio){
        Utente utente = utenteService.cercaPerId(idUtente);
        Veicolo veicolo = veicoloService.cercaPerId(idVeicolo);

        if(utente == null || veicolo == null ) {
            return null;
        }

        if (oraInizio<=0){
            return null;
        }

        if (veicolo.isDisponibile() == false) {
            return null;
        }





        boolean serveCasco = veicolo.richiedeCasco();
        boolean haCasco = utente.isCasco();
        if (serveCasco == true && haCasco == false) {
            return null;
        }


        String patenteRichiesta = veicolo.getPatenteRichiesta();
        if (patenteRichiesta != null) {
            boolean haLaPatente = utente.getPatenti().contains(patenteRichiesta);
            if (haLaPatente == false) {
                return null;
            }
        }

        double costoMinimo = veicolo.getTariffa() * minTempoAffitto;
        if (utente.getCredito() < costoMinimo) {
            return null;
        }

        Noleggio noleggio = new Noleggio(contatoreIdNoleggio,utente,veicolo);
        contatoreIdNoleggio=contatoreIdNoleggio+1;
        noleggio.setOraInizio(oraInizio);
        veicolo.setDisponibile(false);
        Database.noleggi.add(noleggio);
        return noleggio;

    }









}
