package com.example.service;

 /**
  * Interfaccia funzionale, definisce un criterio di filtro generico
  * applicabile agli elementi gestiti dai servizi dell'applicazione.
  * @param <T> il tipo di elemento su cui valutare il criterio di filtro
  */
@FunctionalInterface 
public interface CriterioFiltro<T> {

    /**
     * verifica se l'elemento specificato soddisfa il criterio di filtro
     * @param elemento l'elemento da valutare
     * @return {@code true} se l'elemento soddisfa il criterio, {@code false} altrimenti
     */
    boolean verifica(T elemento);

    /**
     * Restituisce un criterio composto che rappresenta la congiunzione logica tra questo criterio e quello specificato
     * @param altro l'altro criterio da combinare in AND
     * @return un nuovo {@code CriterioFiltro} che risulta vero solo se entrambi i criteri sono soddisfatti
     * @throws NullPointerException se {@code altro} è {@code null}
     */
    default CriterioFiltro<T> and(CriterioFiltro<? super T> altro) {
        if (altro == null) {
            throw new NullPointerException("Il criterio da combinare non può essere null");
        }
        return elemento -> this.verifica(elemento) && altro.verifica(elemento);
    }

    /**
     * Restituisce un criterio composto che rappresenta la disgiunzione logica tra questo criterio e quello specificato
     * @param altro l'altro criterio da combinare in OR
     * @return un nuovo {@code CriterioFiltro} che risulta vero se almeno uno dei due criteri è soddisfatto
     * @throws NullPointerException se {@code altro} è {@code null}
     */
    default CriterioFiltro<T> or(CriterioFiltro<? super T> altro) {
        if (altro == null) {
            throw new NullPointerException("Il criterio da combinare non può essere null");
        }
         return elemento -> this.verifica(elemento) || altro.verifica(elemento);
    }

    /**
     * Restituisce un criterio che rappresenta la negazione logica di questo criterio
     * @return un nuovo {@code CriterioFiltro} con esito opposto rispetto a quello corrente
     */
    default CriterioFiltro<T> negate() {
        return elemento -> !this.verifica(elemento);
    }
}