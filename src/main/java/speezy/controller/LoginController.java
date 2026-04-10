package speezy.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import speezy.model.LibraryManager;
import speezy.model.UserManager;

public class LoginController {

    @FXML private TextField usernameField;

    private static UserManager userManager = new UserManager();
    private static LibraryManager libraryManager = new LibraryManager();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();

        if (username.isEmpty()) return;

        userManager.login(username);
        libraryManager.setUser(username);

        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/speezy/App.fxml")
            );

            Stage stage = (Stage) usernameField.getScene().getWindow();
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(
                getClass().getResource("/speezy/style.css").toExternalForm()
            );
            stage.setScene(scene);
            getClass().getResource("/speezy/style.css").toExternalForm();

            // Pass managers to main controller
            AppController controller = loader.getController();
            controller.init(userManager, libraryManager);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

