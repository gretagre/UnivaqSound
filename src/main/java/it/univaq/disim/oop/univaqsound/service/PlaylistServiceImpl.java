package it.univaq.disim.oop.univaqsound.service;

import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.Playlist;
import it.univaq.disim.oop.univaqsound.model.Utente;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

public class PlaylistServiceImpl implements PlaylistService{
    @Override
    public Playlist creaPlaylist(Utente utente, String nome, String descrizione) throws DatiNonValidiException, DuplicatoException {
        if (utente == null) {
            throw new DatiNonValidiException("L'utente non può essere nullo.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new DatiNonValidiException("Il nome della playlist non può essere nullo.");
        }
        for (Playlist p : utente.getListPlaylist()) {
            if (p.getNome().equalsIgnoreCase(nome.trim())) {
                throw new DuplicatoException("Esiste già una playlist con questo nome.");
            }
        }
        Playlist nuova = new Playlist(nome.trim(), descrizione);
        utente.aggiungiPlaylist(nuova);
        return nuova;
    }

    @Override
    public void modificaPlaylist(Utente utente, Playlist playlist, String nome, String descrizione) throws DatiNonValidiException, ElementoNonTrovatoException, DuplicatoException {
        if (utente == null) {
            throw new DatiNonValidiException("L'utente non può essere nullo.");
        }
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        if (nome == null || nome.trim().isEmpty()) {
            throw new DatiNonValidiException("il nuovo nome non può essere vuoto.");
        }
        if (!utente.getListPlaylist().contains(playlist)) {
            throw new ElementoNonTrovatoException("La playlist non appartiene all'utente.");
        }
        for(Playlist p : utente.getListPlaylist()) {
            if (p != playlist && p.getNome().equalsIgnoreCase(nome.trim()))
                throw new DuplicatoException("esiste già una playlist con questo nome");
        }
        playlist.setNome(nome.trim());
        playlist.setDescrizione(descrizione);
    }

    @Override
    public void eliminaPlaylist(Utente utente, Playlist playlist) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (utente == null) {
            throw new DatiNonValidiException("L'utente non può essere nullo");
        }
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        if (!utente.getListPlaylist().contains(playlist)) {
            throw new ElementoNonTrovatoException("La playlist non appartiene all'utente.");
        }
        utente.eliminaPlaylist(playlist);
    }

    @Override
    public List<Playlist> getPlaylistUtente(Utente utente) throws DatiNonValidiException {
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere nullo");
        }
        return utente.getListPlaylist();
    }

    @Override 
    public void aggiungiBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, DuplicatoException {
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        if (brano == null) {
            throw new DatiNonValidiException("Il brano non può essere nullo.");
        }
        if (playlist.getBrani().contains(brano)) {
            throw new DuplicatoException("Il brano è già presente nella playlist.");
        }
        playlist.aggiungiBrano(brano);
    }

    @Override
    public void rimuoviBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        if (brano == null) {
            throw new DatiNonValidiException("Il brano non può essere nullo.");
        }
        if (!playlist.getBrani().contains(brano)) {
            throw new ElementoNonTrovatoException("Il brano non è presente nella playlist.");
        }
        playlist.rimuoviBrano(brano);
    }

    @Override
    public void spostaBrano(Playlist playlist, int indicePartenza, int indiceArrivo) throws DatiNonValidiException {
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        int dimensione = playlist.getBrani().size();
        if (indicePartenza < 0 || indicePartenza >= dimensione || indiceArrivo < 0 ||indiceArrivo >= dimensione) {
            throw new DatiNonValidiException("Gli indici di spostamento non sono validi.");
        }
        playlist.spostaBrano(indicePartenza, indiceArrivo);
    }

    @Override
    public int calcolaDurataTotale(Playlist playlist) throws DatiNonValidiException {
        if (playlist == null) {
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        }
        return playlist.durataTotale();
    }
}