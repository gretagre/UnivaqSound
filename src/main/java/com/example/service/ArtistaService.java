package com.example.service;

import com.example.model.Artista;
import com.example.model.ArtistaGruppo;
import com.example.service.exception.DatiNonValidiException;
import com.example.service.exception.DuplicatoException;
import com.example.service.exception.ElementoNonTrovatoException;

public interface ArtistaService extends CatalogoService<Artista> {
    
    void aggiungiComponente(ArtistaGruppo gruppo, Artista componente) throws ElementoNonTrovatoException, DuplicatoException, DatiNonValidiException, ServiceException;

    void rimuoviComponente(ArtistaGruppo gruppo, Artista componente) throws ElementoNonTrovatoException, DatiNonValidiException, ServiceException;
}
