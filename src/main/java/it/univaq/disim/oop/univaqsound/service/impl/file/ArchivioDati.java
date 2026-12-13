//gre
package it.univaq.disim.oop.univaqsound.service.impl.file;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import it.univaq.disim.oop.univaqsound.model.Album;
import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.CodaRiproduzione;
import it.univaq.disim.oop.univaqsound.model.CronologiaAscolti;
import it.univaq.disim.oop.univaqsound.model.Player;
import it.univaq.disim.oop.univaqsound.model.Playlist;
import it.univaq.disim.oop.univaqsound.model.Utente;


public class ArchivioDati implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private List<Artista> artisti;
    private List<Album> album;
    private List<Brano> brani;
    private List<Playlist> playlist;
    private List<CronologiaAscolti> cronologiaAscolti;
    private Utente utente;
    private CodaRiproduzione codaRiproduzione;
    private Player player;

    public ArchivioDati() {
        this.artisti = new ArrayList<>();
        this.album = new ArrayList<>();
        this.brani = new ArrayList<>();
        this.playlist = new ArrayList<>();
        this.cronologiaAscolti = new ArrayList<>();
    }

    public List<Artista> getArtisti() {
        return artisti;
    }

    public void setArtisti(List<Artista> artisti) {
        if(artisti != null) {
            this.artisti = artisti;
        } else {
            this.artisti = new ArrayList<>();
        }
    }

    public List<Album> getAlbum() {
        return album;
    }

    public void setAlbum(List<Album> album) {
        if(album != null) {
            this.album = album;
        } else {
            this.album = new ArrayList<>();
        }
    }

    public List<Brano> getBrani() {
        return brani;
    }

    public void setBrani(List<Brano> brani) {
        if(brani != null) {
            this.brani = brani;
        } else {
            this.brani = new ArrayList<>();
        }
    }

    public List<Playlist> getPlaylist() {
        return playlist;
    }

    public void setPlaylist(List<Playlist> playlist) {
        if(playlist != null) {
            this.playlist = playlist;
        } else {
            this.playlist = new ArrayList<>();
        }
    }

    public List<CronologiaAscolti> getCronologiaAscolti() {
        return cronologiaAscolti;
    }

    public void setCronologiaAscolti(List<CronologiaAscolti> cronologiaAscolti) {
        if(cronologiaAscolti != null) {
            this.cronologiaAscolti = cronologiaAscolti;
        } else {
            this.cronologiaAscolti = new ArrayList<>();
        }
    }

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public CodaRiproduzione getCodaRiproduzione() {
        return codaRiproduzione;
    }

    public void setCodaRiproduzione(CodaRiproduzione codaRiproduzione) {
        this.codaRiproduzione = codaRiproduzione;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }
}