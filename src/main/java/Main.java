import model.Automobile;
import model.Furgoncino;
import model.Noleggio;
import model.Utente;
import service.NoleggioService;
import service.UtenteService;
import service.VeicoloService;
import database.Database;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main (String [] args){
        UtenteService us = new UtenteService();
        VeicoloService vs = new VeicoloService();
        NoleggioService ns = new NoleggioService();


        ArrayList<String> patentiMichele = new ArrayList<>();
        patentiMichele.add("B");

        ArrayList<String> patentiMario = new ArrayList<>();
        patentiMario.add("B");

        ArrayList<String> patentiEdoardo= new ArrayList<>();
        patentiEdoardo.add("D");

        us.registraNuovoUtente(new Utente(1,"michele","saia", "04/11/96","sdnsndsj",true, patentiMichele,0));
        us.registraNuovoUtente(new Utente(2, "Mario", "Rossi", "01/01/90",
                "RSSMRA90A01H501Z", true, patentiMario, 0));

        us.registraNuovoUtente(new Utente(3, "Edoardo", "Blu", "03/06/98",
                "DENJDFNDKM", false, patentiEdoardo, 600));


        vs.aggiungiVeicolo(new Automobile(1, "Pescara Centro", 0.30, "AB123CD", 80));

        vs.aggiungiVeicolo(new Furgoncino(1,"portanuova",120,"SKSF43J",50));

        Noleggio n1 = ns.affittaVeicolo(1, 1, 600);
        System.out.println("Senza credito: " + n1);


        Noleggio n2 =ns.affittaVeicolo(1,1,12);
        System.out.println("senza credito : "+ n2);
        System.out.println("è disponibile ? " + vs.cercaPerId(1).isDisponibile());

        us.ricaricaCredito(1,200);
        System.out.println(" Il credito residuo è: "+us.cercaPerId(1).getCredito());

        Noleggio n3 =ns.affittaVeicolo(1,1,12);
        System.out.println("noleggio riuscito: "+ n3);
        System.out.println("Disponibile? " + vs.cercaPerId(1).isDisponibile());

        Noleggio n4 = ns.affittaVeicolo(1, 1, 605);
        System.out.println("Già affittato: " + n4);

        System.out.println("Noleggi già avvenuti: " + Database.noleggi.size());



        System.out.println("Ora negativa " + ns.affittaVeicolo(1, 2, -5));

        us.ricaricaCredito(1, -100);
        System.out.println("ricarivca negativa: " + us.cercaPerId(1).getCredito());

        System.out.println("Ricarica utente non creato: " + us.ricaricaCredito(99, 10));





    }
}
