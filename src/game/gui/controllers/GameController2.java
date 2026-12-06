package game.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.stage.Stage;

import java.io.IOException;

public class GameController2 {

    private Stage stage;
    private Parent root;
    private Scene scene;
    private String selectedSide;

    @FXML
    public void initialize() {
        System.out.println("🎮 GameController2 initialized - Choose your monster! 🎮");
    }

    public void setSelectedSide(String side) {
        this.selectedSide = side;
    }

    public void switchToMain3(ActionEvent actionEvent) throws IOException {
        System.out.println("Side: " + selectedSide);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/game/gui/views/main3.fxml"));
        root = loader.load();

        GameController3 gameController3 = loader.getController();
        gameController3.setSelectedSide(selectedSide);

        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}