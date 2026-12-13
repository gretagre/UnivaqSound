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
import java.util.ArrayList;

public class UtenteServiceImpl implements UtenteService {
    private final List<Utente> utentiRegistrati;
    private Utente utenteCorrente;

    public UtenteServiceImpl(){
        this.utentiRegistrati = new ArrayList<>();
        this.utenteCorrente = null;
    }

    @Override
    public Utente registraUtente(String nome, String cognome, String email, LocalDate dataDiNascita) throws DatiNonValidiException, DuplicatoException {
        if (nome == null || nome.trim().isEmpty()){
            throw new DatiNonValidiException("il nome non può essere vuoto.");
        }
        if (cognome == null || cognome.trim().isEmpty()){
            throw new DatiNonValidiException("il cognome non può essere vuoto.");
        }
        if (email == null || email.trim().isEmpty()){
            throw new DatiNonValidiException("l'indirizzo email non può essere vuoto.");
        }
        if (dataDiNascita == null || dataDiNascita.isAfter(LocalDate.now())){
            throw new DatiNonValidiException("la data di nascita non è valida.");
        }
        for (Utente u : utentiRegistrati) {
            if(u.getEmail().equalsIgnoreCase(email.trim())) {
                throw new DuplicatoException("esiste già un utente con questa email.");
            }
        }
        Utente nuovo = new Utente (nome.trim(), cognome.trim(), email.trim(), dataDiNascita);
        utentiRegistrati.add(nuovo);
        return nuovo;
    }

    @Override
    public Utente login(String email) throws DatiNonValidiException, ElementoNonTrovatoException {
        if (email == null || email.trim().isEmpty()) {
            throw new DatiNonValidiException("L'email non può essere vuota.");
        }
        for (Utente u : utentiRegistrati) {
            if (u.getEmail().equalsIgnoreCase(email.trim())) {
                this.utenteCorrente = u;
                return u;
            }
        }
        throw new ElementoNonTrovatoException("Nessun utente trovato con questa email.");
    }

    @Override
    public void logout(){
        this.utenteCorrente = null;
    }

    @Override
    public Utente getUtenteCorrente(){
        return this.utenteCorrente;
    }

    @Override
    public void modificaProfilo(Utente utente, String nome, String cognome, LocalDate dataDiNascita) throws DatiNonValidiException, ElementoNonTrovatoException{
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere vuoto.");
        }
        if (!utentiRegistrati.contains(utente)){
            throw new ElementoNonTrovatoException("L'utente non risulta registrato.");
        }
        if (nome == null || nome.trim().isEmpty()){
            throw new DatiNonValidiException("il nome non può essere vuoto.");
        }
        if (cognome == null || cognome.trim().isEmpty()){
            throw new DatiNonValidiException("il cognome non può essere vuoto.");
        }
        if (dataDiNascita == null || dataDiNascita.isAfter(LocalDate.now())){
            throw new DatiNonValidiException("la data di nascita non è valida.");
        }
        utente.setNome(nome.trim());
        utente.setCognome(cognome.trim());
        utente.setDataDiNascita(dataDiNascita);
    }

    @Override
    public void aggiungiPreferenza(Utente utente, GenereMusicale genere) throws DatiNonValidiException, DuplicatoException{
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere vuoto.");
        }
        if (genere == null) {
            throw new DatiNonValidiException("il genere musicale non può essere vuoto.");
        }
        if (!utente.aggiungiPreferenza(genere)) {
            throw new DuplicatoException("il genere è già presente tra le preferenze.");
        }
    }

    @Override
    public void rimuoviPreferenza(Utente utente, GenereMusicale genere) throws DatiNonValidiException, ElementoNonTrovatoException{
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere vuoto.");
        }
        if (genere == null) {
            throw new DatiNonValidiException("il genere musicale non può essere vuoto.");
        }
        if (!utente.rimuoviPreferenza(genere)) {
            throw new ElementoNonTrovatoException("il genere non è presente tra le preferenze.");
        }
    }

    @Override
    public void registraAscolto(Utente utente, Brano brano, int durataEffettiva) throws DatiNonValidiException{
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere vuoto.");
        }
        if (brano == null) {
            throw new DatiNonValidiException("il brano non può essere vuoto.");
        }
        if (durataEffettiva <= 0) {
            throw new DatiNonValidiException("la durata effettiva non può essere negativa.");
        }
        CronologiaAscolti ascolto = new CronologiaAscolti (brano, durataEffettiva);
        utente.registraAscolto(ascolto);
    }

    @Override
    public List<CronologiaAscolti> getCronologiaUtente(Utente utente) throws DatiNonValidiException{
        if (utente == null) {
            throw new DatiNonValidiException("l'utente non può essere nullo.");
        }
        return utente.getCronologia();
    }
}