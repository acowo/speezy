package speezy.controller;

import javafx.scene.control.ListCell;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import speezy.model.LibraryManager;
import speezy.model.Song;

public class SongCell extends ListCell<Song> {

    private final LibraryManager library;

    private final Label icon = new Label();
    private final Label text = new Label();
    private final HBox root = new HBox(10);

    public SongCell(LibraryManager library) {
        this.library = library;

        root.getChildren().addAll(icon, text);

        icon.setOnMouseClicked(e -> toggleLibrary());
    }

    private void toggleLibrary() {
        Song song = getItem();
        if (song == null) return;

        if (library.contains(song)) {
            library.removeSong(song);
        } else {
            library.addSong(song);
        }

        updateItem(song, false);
    }

    @Override
    protected void updateItem(Song song, boolean empty) {
        super.updateItem(song, empty);

        if (empty || song == null) {
            setGraphic(null);
            return;
        }

        boolean inLibrary = library.contains(song);

        icon.setText(inLibrary ? "♥" : "✕");

        text.setText(song.toString());

        setGraphic(root);
    }
}