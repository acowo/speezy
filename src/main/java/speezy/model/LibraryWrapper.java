package speezy.model;

import java.util.List;

public class LibraryWrapper extends Library {

    public LibraryWrapper(List<Song> songs) {
        super();
        songs.forEach(this::addSong);
    }
}