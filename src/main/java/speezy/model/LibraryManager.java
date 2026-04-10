package speezy.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import speezy.saveload.SaveLoad;

public class LibraryManager {

    private final ObservableList<Song> library = FXCollections.observableArrayList();
    private String currentUsername;

    public ObservableList<Song> getSongs() {
        return library;
    }

    public void addSong(Song song) {
        if (!library.contains(song)) {
            library.add(song);
        }
    }

    public void removeSong(Song song) {
        library.remove(song);
    }

    public boolean contains(Song song) {
        return library.contains(song);
    }

    public void setUser(String username) {
        this.currentUsername = username;
        load();
    }

    public boolean save() {
        if (currentUsername != null) {
            return SaveLoad.save(library, currentUsername);
        }
        return false;
    }

    public void load() {
        if (currentUsername != null) {
            library.setAll(SaveLoad.load(currentUsername));
        }
    }
    public void sortByTitle() {
    FXCollections.sort(library,
            (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle()));
    }

    public void sortByArtist() {
        FXCollections.sort(library,
                (a, b) -> a.getArtists().get(0)
                        .compareToIgnoreCase(b.getArtists().get(0)));
    }

    public long totalLibraryDuration() {
        return library.stream()
                .mapToLong(Song::getDurationMs)
                .sum();
    }
}