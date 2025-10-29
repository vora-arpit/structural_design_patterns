package com.designpatterns.proxy;

import java.util.ArrayList;
import java.util.List;

public class RealSongService implements SongService {
    private final List<Song> songs = new ArrayList<>();

    public RealSongService() {
        songs.add(new Song(1, "Blinding Lights", "The Weeknd", "After Hours", 200));
        songs.add(new Song(2, "Levitating", "Dua Lipa", "Future Nostalgia", 203));
        songs.add(new Song(3, "Peaches", "Justin Bieber", "Justice", 198));
        songs.add(new Song(4, "Save Your Tears", "The Weeknd", "After Hours", 215));
        songs.add(new Song(5, "Positions", "Ariana Grande", "Positions", 190));
    }

    @Override
    public Song searchById(Integer songID) {
        delay();
        return songs.stream().filter(s -> s.getId() == songID).findFirst().orElse(null);
    }

    @Override
    public List<Song> searchByTitle(String title) {
        delay();
        return songs.stream().filter(s -> s.getTitle().equalsIgnoreCase(title)).toList();
    }

    @Override
    public List<Song> searchByAlbum(String album) {
        delay();
        return songs.stream().filter(s -> s.getAlbum().equalsIgnoreCase(album)).toList();
    }

    private void delay() {
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }
}
