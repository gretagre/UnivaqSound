//Creare ServiceException come classe padre (consigliata): create ServiceException extends Exception nel package service e fate estendere ServiceException alle vostre 5 eccezioni
package it.univaq.disim.oop.univaqsound.service;

import java.util.Comparator;
import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Ricercabile;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.DuplicatoException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

/**
 * Interfaccia generica per la gestione delle operazioni CRUD, ricerca, filtraggio e ordinamento su entità ricercabili
 * @param <T> il tipo di entità gestita dal catalogo, vincolato a {@link Ricercabile}
 */
public interface CatalogoService<T extends Ricercabile> {
    
    /**
     * Aggiunge un nuovo elemento al catalogo dopo averne validati i dati e verificato l'assenza di duplicati
     * @param elemento l'elemento da inserire
     * @throws DuplicatoException se lo stesso elemento è già presente
     * @throws DatiNonValidiException se i dati dell'elemento non sono validi
     * @throws ServiceException in caso di errore di persistenza o di sistema
     */
    void aggiungi(T elemento) throws DuplicatoException, DatiNonValidiException, ServiceException;
    
    /**
     * Sostituisce un elemento nel catalogo con una sua versione aggiornata
     * @param vecchio l'elemento attualmente presente nel catalogo
     * @param nuovo l'elemento con i dati aggiornati
     * @throws ElementoNonTrovatoException se l'elemento da modificare non è presente
     * @throws DatiNonValidiException se i nuovi dati non sono validi
     * @throws DuplicatoException se i nuovi dati entrano in conflitto con un elemento già esistente
     * @throws ServiceException in caso di errore di persistenza o di sistema
     */ 
    void modifica(T vecchio, T nuovo) throws ElementoNonTrovatoException, DatiNonValidiException, DuplicatoException, ServiceException;

    /**
     * Rimuove un elemento dal catalogo
     * @param elemento l'elemento da rimuovere 
     * @throws ElementoNonTrovatoException se l'elemento non è presente nel catalogo
     * @throws ServiceException in caso di errore di persistenza o di sistema
     */
    void rimuovi(T elemento) throws ElementoNonTrovatoException, ServiceException;

    /**
     * Restituisce tutti gli elementi presenti nel catalogo
     * @return la lista degli elementi del catalogo
     * @throws ServiceException in caso di errore di lettura o di sistema
     */
    List<T> trovaTutti() throws ServiceException;

    /**
     * Esegue una ricerca testuale sugli elementi del catalogo sfruttando il contratto {@link Ricercabile}
     * @param query la stringa di ricerca
     * @return la lista degli elementi che corrispondono alla query
     * @throws ServiceException in caso di errore di lettura o di sistema
     */
    List<T> cercaPerTesto(String query) throws ServiceException;
    
    /**
     * Filtra gli elementi del catalogo secondo un criterio personalizzato
     * @param criterio il criterio di filtro da applicare
     * @return la lista degli elementi che soddisfano il criterio
     * @throws ServiceException in caso di errore di lettura o di sistema
     */
    List<T> filtra(CriterioFiltro<T> criterio) throws ServiceException;

    /**
     * Restituisce gli elementi del catalogo ordinati secondo il comparatore specificato
     * @param comparatore il comparatore che definisce l'ordinamento
     * @return la lista ordinata degli elementi
     * @throws ServiceException in caso di errore di lettura o di sistema
     */
    List<T> ordina(Comparator<T> comparatore) throws ServiceException;
}