package it.univaq.disim.oop.univaqsound.service;

import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.model.ArtistaGruppo;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

public interface ArtistaService extends CatalogoService<Artista> {
    
    void aggiungiComponente(ArtistaGruppo gruppo, Artista componente) throws ElementoNonTrovatoException, DuplicatoException, DatiNonValidiException, ServiceException;

    void rimuoviComponente(ArtistaGruppo gruppo, Artista componente) throws ElementoNonTrovatoException, DatiNonValidiException, ServiceException;
}
