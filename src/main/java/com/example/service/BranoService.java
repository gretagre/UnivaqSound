//agg jd
package com.example.service;

import com.example.model.Brano;
import com.example.model.GenereMusicale;
import com.example.model.Album;
import com.example.model.Artista;
import java.util.List;
import com.example.service.exception.DatiNonValidiException;
import com.example.service.exception.ElementoNonTrovatoException;

public interface BranoService extends CatalogoService<Brano> {

    List<Brano> trovaPerAlbum(Album album) throws DatiNonValidiException, ServiceException;

    List<Brano> trovaPerArtista(Artista artista) throws DatiNonValidiException, ServiceException;

    List<Brano> trovaPerGenere(GenereMusicale genere) throws DatiNonValidiException, ServiceException;

    List<Brano> trovaPerAnno(int annoPubblicazione) throws DatiNonValidiException, ServiceException;

    List<Brano> trovaPerDurata(int durataMinima, int durataMassima) throws DatiNonValidiException, ServiceException;

    void incrementaAscolti(Brano brano) throws ElementoNonTrovatoException, ServiceException;
}
