package it.univaq.disim.oop.univaqsound.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Utente {
    private String nome;
    private String cognome;
    private final String email;
    private LocalDate dataDiNascita;
    private final Set<GenereMusicale> preferenzeMusicali;
    private final List<Playlist> listaPlaylist;
    private final List<CronologiaAscolti> cronologia;

    public Utente(String nome, String cognome, String email, LocalDate dataDiNascita) {
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataDiNascita = dataDiNascita;
        this.preferenzeMusicali = new HashSet<>();
        this.listaPlaylist = new ArrayList<>();
        this.cronologia = new ArrayList<>();
    }

    /* metodi get */
    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public Set<GenereMusicale> getPreferenzeMusicali() {
        return Collections.unmodifiableSet(preferenzeMusicali); /* in sola lettura */
    }

    public List<Playlist> getListPlaylist() {
        return Collections.unmodifiableList(listaPlaylist);
    }

    public List<CronologiaAscolti> getCronologia() {
        return Collections.unmodifiableList(cronologia);
    }

    /* metodi set */
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public boolean aggiungiPreferenza(GenereMusicale genere) {
        return preferenzeMusicali.add(genere);
    }

    public boolean rimuoviPreferenza(GenereMusicale genere) {
        return preferenzeMusicali.remove(genere);
    }

    public boolean aggiungiPlaylist(Playlist playlist) {
        return listaPlaylist.add(playlist);
    }

    public boolean eliminaPlaylist(Playlist playlist) {
        return listaPlaylist.remove(playlist);
    }

    public void registraAscolto(CronologiaAscolti ascolto) {
        cronologia.add(ascolto);
    }

    public int tempoTotaleAscolto() {
        return cronologia.stream().mapToInt(CronologiaAscolti::getDurataEffettiva).sum();
    }

    /**
     * per verificare quando due oggetti di tipo Utente rappresentano la stessa
     * persona (hanno la stessa email) 
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Utente))
            return false;
        Utente utente = (Utente) o;
        return Objects.equals(email, utente.email);
    }

    /**
     * restituisce il codice hash dell'indirizzo email dell'utente
     */
    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    @Override
    public String toString() {
        return nome + " " + cognome + " " + email;
    }
}