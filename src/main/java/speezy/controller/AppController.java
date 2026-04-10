package speezy.controller;

import java.util.List;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import speezy.api.MusicBrainzService;
import speezy.model.LibraryManager;
import speezy.model.Song;
import speezy.model.UserManager;

public class AppController {

    @FXML private TextField artistSearchBar;
    @FXML private TextField titleSearchBar;
    @FXML private ListView<Song> searchResults;
    @FXML private ListView<Song> libraryList;
    @FXML private Label currentUserLabel;
    @FXML private Label totalDurationLabel;
    @FXML private Label searchFeedbackLabel;
    @FXML private Label libraryFeedbackLabel;


    private final javafx.collections.ObservableList<Song> searchList = javafx.collections.FXCollections.observableArrayList();
    private LibraryManager libraryManager;
    
    private UserManager userManager;
    private MusicBrainzService musicService = new MusicBrainzService();

    /**
     * Called automatically by JavaFX.
     * We keep this EMPTY to avoid initializing before login.
     */
    @FXML
    public void initialize() {
        // Intentionally empty
    }

    /**
     * Called from LoginController after successful login.
     */
    public void init(UserManager userManager, LibraryManager libraryManager) {
        this.userManager = userManager;
        this.libraryManager = libraryManager;

        setupUI();
    }

    private void updateTotalDuration() {
        long totalMs = libraryManager.totalLibraryDuration();

        long totalSeconds = totalMs / 1000;
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;

        totalDurationLabel.setText(
            "Total duration: " + minutes + ":" + String.format("%02d", seconds)
        );
    }

    /**
     * Sets up bindings between model and UI.
     */
    private void setupUI() {

        searchResults.setItems(searchList);

        searchResults.setCellFactory(list -> new SongCell(libraryManager));
        libraryList.setCellFactory(list -> new SongCell(libraryManager));

        currentUserLabel.setText("Logged in as: " +
                userManager.getCurrentUser().getUsername());

        updateTotalDuration();
        
        libraryList.setItems(libraryManager.getSongs());
        libraryManager.getSongs().addListener((javafx.collections.ListChangeListener<Song>) change -> {
            searchResults.refresh();
            libraryList.refresh();
            updateTotalDuration();
        });
    }

    @FXML
    private void handleSortTitle() {
        libraryManager.sortByTitle();
    }

    @FXML
    private void handleSortArtist() {
        libraryManager.sortByArtist();
    }

    @FXML
    private void handleSave() {
        boolean success = libraryManager.save();

        if (success) {
            libraryFeedbackLabel.setStyle("-fx-text-fill: green;");
            libraryFeedbackLabel.setText("Library saved successfully.");
        } else {
            libraryFeedbackLabel.setStyle("-fx-text-fill: red;");
            libraryFeedbackLabel.setText("Failed to save library.");
            showAlert("Save failed", "Could not save library to file.");
        }
    }


    private void showAlert(String title, String message) {
        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }

    /**
     * Handles search button click.
    */
    @FXML
    private void handleSearch() {

        searchFeedbackLabel.setText("");

        String titleQuery = titleSearchBar.getText();
        String artistQuery = artistSearchBar.getText();

        boolean hasTitle = titleQuery != null && !titleQuery.isBlank();
        boolean hasArtist = artistQuery != null && !artistQuery.isBlank();

        if (!hasTitle && !hasArtist) {
            searchFeedbackLabel.setText("Please enter a search.");
            searchList.clear();
            return;
        }

        List<Song> results;

        try {
            if (hasTitle && !hasArtist) {
                results = musicService.searchRecordings("recording:" + titleQuery);
            } else if (!hasTitle) {
                results = musicService.searchRecordings("artist:" + artistQuery);
            } else {
                results = musicService.searchRecordings(
                        "recording:" + titleQuery + " AND artist:" + artistQuery
                );
            }

            if (results.isEmpty()) {
                searchFeedbackLabel.setText("No results found (or network issue).");
            }
            searchList.setAll(results);

        } catch (Exception e) {
            showAlert("Search failed", "Could not fetch results. Check your internet connection.");
        }
    }

    @FXML
    private void handleLogout() {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/speezy/Login.fxml")
            );

            Stage stage = (Stage) libraryList.getScene().getWindow();
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(
                getClass().getResource("/speezy/style.css").toExternalForm()
            );
            stage.setScene(scene);
            getClass().getResource("/speezy/style.css").toExternalForm();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}