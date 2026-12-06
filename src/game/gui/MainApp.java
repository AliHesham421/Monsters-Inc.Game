package game.gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.net.URL;
import java.util.Objects;

public class MainApp extends Application {
    public static MediaPlayer mediaPlayer;
    @Override
    public void start(Stage primaryStage) throws Exception {
        String musicFile = Objects.requireNonNull(getClass().getResource("/game/gui/views/audio/Monsters_inc_theme.mp3")).toExternalForm();
        Media media = new Media(musicFile);
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.play();
        URL fxmlLocation = getClass().getResource("/game/gui/views/front.fxml");
        if (fxmlLocation == null) {
            System.err.println("Cannot find front.fxml!");
            System.err.println("Looking in: " + getClass().getResource("/"));
            return;
        }
        System.out.println("Loading FXML from: " + fxmlLocation);
        Parent root = FXMLLoader.load(fxmlLocation);

        primaryStage.setTitle("My Game");
        primaryStage.setScene(new Scene(root, 1280, 800));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}