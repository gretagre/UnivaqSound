package it.univaq.disim.oop.univaqsound.service;

import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.Utente;
import it.univaq.disim.oop.univaqsound.model.GenereMusicale;
import it.univaq.disim.oop.univaqsound.model.CronologiaAscolti;

import java.time.LocalDate;
import java.util.List;

public interface UtenteService {
    Utente registraUtente(String nome, String cognome, String email, LocalDate dataDiNascita) throws DatiNonValidiException, DuplicatoException;

    Utente login(String email) throws DatiNonValidiException, ElementoNonTrovatoException;

    void logout();

    Utente getUtenteCorrente();

    void modificaProfilo(Utente utente, String nome, String cognome, LocalDate dataDiNascita) throws DatiNonValidiException, ElementoNonTrovatoException;

    void aggiungiPreferenza(Utente utente, GenereMusicale genere) throws DatiNonValidiException, DuplicatoException;

    void rimuoviPreferenza(Utente utente, GenereMusicale genere) throws DatiNonValidiException, ElementoNonTrovatoException;

    void registraAscolto(Utente utente, Brano brano, int durataEffettiva) throws DatiNonValidiException; 

    List<CronologiaAscolti> getCronologiaUtente(Utente utente) throws DatiNonValidiException;
}