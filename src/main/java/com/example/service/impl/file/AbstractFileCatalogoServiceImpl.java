package com.example.service.impl.file;

import java.util.Comparator;
import java.util.List;

import com.example.model.Ricercabile;
import com.example.service.CatalogoService;
import com.example.service.CriterioFiltro;
import com.example.service.exception.DatiNonValidiException;
import com.example.service.exception.DuplicatoException;
import com.example.service.exception.ElementoNonTrovatoException;

public abstract class AbstractFileCatalogoServiceImpl<T extends Ricercabile> implements CatalogoService<T> {

    @Override 
    public void aggiungi(T elemento) throws DuplicatoException, DatiNonValidiException, ServiceException {

    }

    @Override
    public void modifica(T vecchio, T nuovo) throws ElementoNonTrovatoException, DatiNonValidiException, DuplicatoException, ServiceException {

    }

    @Override 
    public void rimuovi(T elemento) throws ElementoNonTrovatoException, ServiceException {

    }

    @Override 
    public List<T> trovaTutti() throws ServiceException {

    }

    @Override 
    public List<T> cercaPerTesto(String query) throws ServiceException {

    }

    @Override 
    public List<T> filtra(CriterioFiltro<T> criterio) throws ServiceException {

    }

    @Override
    public List<T> ordina(Comparator<T> comparatore) throws ServiceException {
        
    }
}
