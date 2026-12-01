package com.example.service;

import java.util.List;

import com.example.model.*;
import com.example.service.exception.*;

public class PlaylistServiceImpl implements PlaylistService{
    @Override
    public Playlist creaPlaylist(Utente utente, String nome, String descrizione) throws DatiNonValidiException, DuplicatoException {
        if (utente == null) throw new DatiNonValidiException("L'utente non può essere nullo.");
        return utente.creaPlaylist(nome, descrizione);
    }

    @Override
    public void modificaPlaylist(Utente utente, Playlist playlist, String nome, String descrizione) throws DatiNonValidiException, ElementoNonTrovatoException, DuplicatoException {
        if (utente == null) 
            throw new DatiNonValidiException("L'utente non può essere nullo.");
        if (playlist == null) 
            throw new DatiNonValidiException("La playlist non può essere nulla");
        if (nome == null || nome.trim().isEmpty()) 
            throw new DatiNonValidiException("il nuovo nome non può essere vuoto");
        for(Playlist p : utente.getListPlaylist()) 
            if (p != playlist && p.getNome().equals(nome.trim()))
                throw new DuplicatoException("esiste già una playlist con questo nome");
        utente.modificaPlaylist(playlist, nome, descrizione);
    }

    @Override
    public void eliminaPlaylist(Utente utente, Playlist playlist) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (utente == null) 
            throw new DatiNonValidiException("L'utente non può essere nullo");
        utente.eliminaPlaylist(playlist);
    }

    @Override
    public List<Playlist> getPlaylistUtente(Utente utente) throws DatiNonValidiException {
        if (utente == null) 
            throw new DatiNonValidiException("l'utente non può essere nullo");
        return utente.getListPlaylist();
    }

    @Override 
    public void aggiungiBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, DuplicatoException {
        if (playlist == null) 
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        playlist.aggiungiBrano(brano);
    }

    @Override
    public void rimuoviBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (playlist == null) 
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        playlist.rimuoviBrano(brano);
    }

    @Override
    public void spostaBrano(Playlist playlist, int indicePartenza, int indiceArrivo) throws DatiNonValidiException {
        if (playlist == null) 
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        playlist.spostaBrano(indicePartenza, indiceArrivo);
    }

    @Override
    public int calcolaDurataTotale(Playlist playlist) throws DatiNonValidiException {
        if (playlist == null) 
            throw new DatiNonValidiException("La playlist non può essere nulla.");
        return playlist.durataTotale();
    }
}