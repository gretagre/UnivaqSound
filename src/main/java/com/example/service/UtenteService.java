package com.example.service;

import com.example.service.exception.DatiNonValidiException;
import com.example.service.exception.DuplicatoException;
import com.example.service.exception.ElementoNonTrovatoException;

import com.example.model.Brano;
import com.example.model.Utente;
import com.example.model.GenereMusicale;
import com.example.model.CronologiaAscolti;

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