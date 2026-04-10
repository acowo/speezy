package speezy.model;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Song> songs = new ArrayList<>();

    public void addSong(Song song) {
        if (!contains(song)) {
            songs.add(song);
        }
    }

    public void removeSong(Song song) {
        songs.removeIf(s ->
            s.getTitle().equalsIgnoreCase(song.getTitle())
            && s.getArtists().equals(song.getArtists())
        );
    }

    public boolean contains(Song song) {
        for (Song s : songs) {
            if (s.getTitle().equalsIgnoreCase(song.getTitle())
                && s.getArtists().equals(song.getArtists())) {
                return true;
            }
        }
        return false;
    }

    public List<Song> getSongs() {
        return songs;
    }
}