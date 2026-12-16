package it.univaq.disim.oop.univaqsound.model;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import it.univaq.disim.oop.univaqsound.service.exception.AzioneNonConsentitaException;
import it.univaq.disim.oop.univaqsound.service.exception.PlaylistVuotaException;

public class CodaRiproduzione implements Riproducibile{

    private int indiceCorrente;
    private List<Brano> codaOriginali;
    private List<Brano> codaAttiva;
    private boolean shuffle;
    private ModalitaRepeat modalitaRepeat;
    
    public CodaRiproduzione() {
        // Costruttore della coda di riproduzione
        this.codaOriginali = new ArrayList<>();
        this.codaAttiva = new ArrayList<>();
        this.indiceCorrente = -1;
        this.shuffle = false;
        this.modalitaRepeat= ModalitaRepeat.OFF;
    }

    @Override 
    public String getTitolo() {
        // Implementazione del metodo getTitolo
        if (codaAttiva.isEmpty()){
            return "La coda è vuota";
        }
        return "Coda di riproduzione (" + codaAttiva.size() + "brani)";
    }

    @Override
    public int getDurata() {
        // Implementazione del metodo getDurata
        return codaAttiva.stream().mapToInt(Brano::getDurata).sum();
    }
    public void avviaPlaylist(Playlist playlist) throws PlaylistVuotaException {
        // Avvia la riproduzione della playlist
        if (playlist == null || playlist.getBrani() == null || playlist.getBrani().isEmpty()) {
            throw new PlaylistVuotaException("Impossibile avviare la riproduzione di una playlist vuota");
        }

        this.codaOriginali = new ArrayList<>(playlist.getBrani());
        this.codaAttiva = new ArrayList<>(playlist.getBrani());
    }

    public void avanti() throws AzioneNonConsentitaException {
        // Passa al brano successivo nella coda
        if (codaAttiva.isEmpty()) {
            throw new AzioneNonConsentitaException("La coda è vuota non puoi andare avanti");
        }
        if(indiceCorrente + 1 < codaAttiva.size()) {indiceCorrente ++;}
        else if (modalitaRepeat == ModalitaRepeat.REPEAT_ALL) {indiceCorrente = 0;}
        else {throw new AzioneNonConsentitaException("Sei arrivato alla fine della coda");}
    }
    public void indietro() throws AzioneNonConsentitaException {
        // Torna al brano precedente nella coda
        if (codaAttiva.isEmpty()) {
            throw new AzioneNonConsentitaException("La coda è vuota non puoi andare avanti");
        }
        if (indiceCorrente>0) {indiceCorrente--;}
        else {indiceCorrente = 0;}
    }
    public void impostaShuffle(boolean shuffle) {
        // Imposta la modalità shuffle
        this.shuffle=!this.shuffle;
        if (codaAttiva.isEmpty()) return;
        if(shuffle) {
            Collections.shuffle(codaAttiva);
        }
    }
    public void impostaRepeat(ModalitaRepeat modalitaRepeat) {
        // Imposta la modalità di ripetizione
        switch (this.modalitaRepeat) {
            case OFF:
                this.modalitaRepeat = ModalitaRepeat.REPEAT_ONE;
                break;
            case REPEAT_ONE:
                this.modalitaRepeat = ModalitaRepeat.REPEAT_ALL;
                break;
            case REPEAT_ALL:
                this.modalitaRepeat = ModalitaRepeat.OFF;
                break;
            default:
                this.modalitaRepeat = ModalitaRepeat.OFF;
                break;
        }
    }
}
