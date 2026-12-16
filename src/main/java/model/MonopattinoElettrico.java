package model;

public class MonopattinoElettrico extends Veicolo{
    private int livelloElettricita;


    public MonopattinoElettrico (int id, String posizione , double tariffa, int livelloElettrico){
        super(id,posizione,tariffa);
        this.livelloElettricita=livelloElettrico;
    }

    public int getLivelloElettricita() {
        return livelloElettricita;
    }

    public void setLivelloElettricita(int livelloElettricita) {
        this.livelloElettricita = livelloElettricita;
    }

    @Override
    public String getPatenteRichiesta() {
        return super.getPatenteRichiesta();
    }

    @Override
    public boolean richiedeCasco() {
        return super.richiedeCasco();
    }
}
