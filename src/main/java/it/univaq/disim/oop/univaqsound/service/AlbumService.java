package it.univaq.disim.oop.univaqsound.service;

import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Album;
import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

public interface AlbumService extends CatalogoService<Album> {
    List<Album> trovaPerArtista(Artista artista) throws ElementoNonTrovatoException, ServiceException;
}
