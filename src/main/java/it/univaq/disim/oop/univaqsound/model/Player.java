package it.univaq.disim.oop.univaqsound.model;
public class Player {
    private CodaRiproduzione coda;
    private StatoRiproduzione stato;
    private int secondiAvanzamento;

    public Player() {
        this.coda = new CodaRiproduzione();
        this.stato = StatoRiproduzione.STOP;
        this.secondiAvanzamento = 0;
    }
    
    public CodaRiproduzione getCoda() {
        return coda;
    }
    public void setCoda(CodaRiproduzione coda) {
        this.coda = coda;
    }
    public StatoRiproduzione getStato() {
        return stato;
    }
    public void setStato(StatoRiproduzione stato) {
        this.stato = stato;
    }
    public int getSecondiAvanzamento() {
        return secondiAvanzamento;
    }
    public void setSecondiAvanzamento(int secondiAvanzamento) {
        this.secondiAvanzamento = secondiAvanzamento;
    }
}
