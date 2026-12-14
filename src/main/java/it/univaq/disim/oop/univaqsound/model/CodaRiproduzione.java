package it.univaq.disim.oop.univaqsound.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

import it.univaq.disim.oop.univaqsound.service.exception.*;

public class CodaRiproduzione implements Riproducibile{

    private String titoloCoda;
    private int indiceCorrente = -1;
    private List<Brano> braniInCoda = new ArrayList<>();
    private boolean shuffle;
    private ModalitaRepeat modalitaRepeat;
    
    public CodaRiproduzione() {
        // Costruttore della coda di riproduzione
    }
    @Override 
    public String getTitolo() {
        // Implementazione del metodo getTitolo
        return this.titoloCoda;
    }
    @Override
    public int getDurata() {
        // Implementazione del metodo getDurata
        int durataTotale = 0;
    }
    public void avviaPlaylist(Playlist playlist) throws PlaylistVuotaException {
        // Avvia la riproduzione della playlist
    }
    public Brano avanti() {
        // Passa al brano successivo nella coda
    }
    public Brano indietro() {
        // Torna al brano precedente nella coda
    }
    public void impostaShuffle(boolean shuffle) {
        // Imposta la modalità shuffle
    }
    public void impostaRepeat(ModalitaRepeat modalitaRepeat) {
        // Imposta la modalità di ripetizione
    }
}
