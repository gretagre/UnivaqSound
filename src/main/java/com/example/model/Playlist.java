package com.example.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import com.example.model.interfacce.Riproducibile;

public class Playlist implements Riproducibile {
    private String nome;
    private String descrizione;
    private final LocalDate dataCreazione;
    private final List<Brano> brani;

    public Playlist(String nome, String descrizione) {
        this.nome = nome;
        this.descrizione = descrizione;
        this.dataCreazione = LocalDate.now();
        this.brani = new ArrayList<>();
    }

    /**
     * metodi get
     */

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public LocalDate getDataCreazione() {
        return dataCreazione;
    }

    public List<Brano> getBrani() {
        return Collections.unmodifiableList(brani);
    }

    /**
     * metodi set
     */

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    /**
     * aggiungi brano
     */
    public boolean aggiungiBrano(Brano brano) {
        return brani.add(brano);
    }

    /**
     * rimuovi brano
     */
    public boolean rimuoviBrano(Brano brano) {
        return brani.remove(brano);
    }

    /**
     * riordina playlist
     */
    public void spostaBrano(int iPartenza, int iArrivo) {
        Brano brano = brani.remove(iPartenza);
        brani.add(iArrivo, brano);
    }

    public int durataTotale() {
        return brani.stream().mapToInt(Brano::getDurata).sum();
    }

    @Override
    public String getTitolo() {
        return this.nome;
    }

    @Override
    public int getDurata() {
        return this.durataTotale();
    }
    
    @Override 
    public String toString() {
        return nome + " (" + brani.size() + " brani - " + durataTotale() + " secondi)";
    }

    @Override 
    public boolean equals (Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Playlist))
            return false;
        Playlist playlist = (Playlist) o;
        return nome.equals(playlist.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome);
    }
}