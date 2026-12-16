package database;

import model.Noleggio;
import model.Utente;
import model.Veicolo;

import java.util.ArrayList;
import java.util.List;

public class Database {
    public static List<Utente> utenti = new ArrayList<>();
    public static List<Veicolo> veicoli = new ArrayList<>();
    public static List<Noleggio> noleggi = new ArrayList<>();
}