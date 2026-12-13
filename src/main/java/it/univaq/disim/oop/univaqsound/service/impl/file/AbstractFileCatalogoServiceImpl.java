package it.univaq.disim.oop.univaqsound.service.impl.file;

import java.util.Comparator;
import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Ricercabile;
import it.univaq.disim.oop.univaqsound.service.CatalogoService;
import it.univaq.disim.oop.univaqsound.service.CriterioFiltro;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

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
