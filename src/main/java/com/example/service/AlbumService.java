package com.example.service;

import java.util.List;

import com.example.model.Album;
import com.example.model.Artista;
import com.example.service.exception.ElementoNonTrovatoException;

public interface AlbumService extends CatalogoService<Album> {
    List<Album> trovaPerArtista(Artista artista) throws ElementoNonTrovatoException, ServiceException;
}
