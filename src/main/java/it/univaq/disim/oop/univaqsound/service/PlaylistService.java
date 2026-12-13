package it.univaq.disim.oop.univaqsound.service;

import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.Playlist;
import it.univaq.disim.oop.univaqsound.model.Utente;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

public interface PlaylistService {
    Playlist creaPlaylist(Utente utente, String nome, String descrizione) throws DatiNonValidiException, DuplicatoException;
    
    void modificaPlaylist(Utente utente, Playlist playlist, String  nome, String descrizione) throws DatiNonValidiException, ElementoNonTrovatoException, DuplicatoException;

    void eliminaPlaylist(Utente utente, Playlist playlist) throws DatiNonValidiException, ElementoNonTrovatoException;
    
    void aggiungiBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, DuplicatoException;

    void rimuoviBrano(Playlist playlist, Brano brano) throws DatiNonValidiException, ElementoNonTrovatoException;

    void spostaBrano(Playlist playlist, int indicePartenza, int indiceArrivo) throws DatiNonValidiException;

    List<Playlist> getPlaylistUtente(Utente utente) throws DatiNonValidiException;

    int calcolaDurataTotale(Playlist playlist) throws DatiNonValidiException;
}