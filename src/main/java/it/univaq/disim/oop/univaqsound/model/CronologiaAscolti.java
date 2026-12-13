package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class CronologiaAscolti implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private final Brano brano;
    private final LocalDateTime dataOraAscolto;
    private final int durataEffettiva;

    public CronologiaAscolti(Brano brano, int durataEffettiva) {
        this.brano = brano;
        this.dataOraAscolto = LocalDateTime.now();
        this.durataEffettiva = durataEffettiva;
    }

    public Brano getBrano() {
        return brano;
    }

    public LocalDateTime getDataOraAscolto() {
        return dataOraAscolto;
    }

    public int getDurataEffettiva() {
        return durataEffettiva;
    }
}