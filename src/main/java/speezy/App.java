package speezy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/speezy/Login.fxml")
        );

        Scene scene = new Scene(loader.load());
        scene.getStylesheets().add(getClass().getResource("/speezy/style.css").toExternalForm());
        stage.setScene(scene);
        stage.setTitle("Speezy");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}