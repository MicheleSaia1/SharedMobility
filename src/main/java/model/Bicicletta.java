package model;

public class Bicicletta extends Veicolo{


    public Bicicletta(int id, String posizione , double tariffa){
        super(id, posizione, tariffa);

    }



    @Override
    public boolean richiedeCasco() {
        return true;
    }
}
