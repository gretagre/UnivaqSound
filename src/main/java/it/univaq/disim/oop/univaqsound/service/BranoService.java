//agg jd
package it.univaq.disim.oop.univaqsound.service;

import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.GenereMusicale;
import it.univaq.disim.oop.univaqsound.model.Album;
import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.service.exception.DatiNonValidiException;
import it.univaq.disim.oop.univaqsound.service.exception.ElementoNonTrovatoException;

public interface BranoService extends CatalogoService<Brano> {

    List<Brano> trovaPerAlbum(Album album) throws ElementoNonTrovatoException, ServiceException;

    List<Brano> trovaPerArtista(Artista artista) throws ElementoNonTrovatoException, ServiceException;

    void incrementaAscolti(Brano brano) throws ElementoNonTrovatoException, ServiceException;
}