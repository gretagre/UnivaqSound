//agg jd
package com.example.service;

import java.util.List;

import com.example.model.Brano;
import com.example.model.GenereMusicale;
import com.example.model.Album;
import com.example.model.Artista;
import com.example.service.exception.DatiNonValidiException;
import com.example.service.exception.ElementoNonTrovatoException;

public interface BranoService extends CatalogoService<Brano> {

    List<Brano> trovaPerAlbum(Album album) throws ElementoNonTrovatoException, ServiceException;

    List<Brano> trovaPerArtista(Artista artista) throws ElementoNonTrovatoException, ServiceException;

    void incrementaAscolti(Brano brano) throws ElementoNonTrovatoException, ServiceException;
}