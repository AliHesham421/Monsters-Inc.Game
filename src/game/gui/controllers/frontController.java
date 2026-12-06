package game.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class frontController {

    private Parent root;
    private Stage stage;
    private Scene scene;

    @FXML
    private Pane rootPane;

    @FXML
    public void initialize() {
        System.out.println("🎬 Monsters Inc. Game Launcher - Welcome to Monstropolis! 🎬");

        if (rootPane != null) {
            setupMonstersIncTheme(rootPane);
        }
    }

    public void handleButtonAction(ActionEvent event) throws IOException {
        System.out.println("🚪 Entering Monstropolis...");

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/game/gui/views/main.fxml"));
        root = loader.load();

        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    private void setupMonstersIncTheme(Pane pane) {
        Button startButton = (Button) pane.getChildren().stream().filter(node -> node instanceof Button).findFirst().orElse(null);
        pane.getChildren().clear();
        pane.setStyle(
                "-fx-background-image: url('/game/gui/views/monsters_inc_monsters.jpg');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center;" +
                        "-fx-background-repeat: no-repeat;" +
                        "-fx-background-color: linear-gradient(to bottom, #1a472a, #0d2818);"
        );

        Text title = new Text("MONSTERS INC.");
        title.setFont(Font.font("Impact", 65));
        title.setFill(Color.web("#5dade2"));
        title.setStroke(Color.web("#8e44ad"));
        title.setStrokeWidth(3);
        title.setLayoutX(420);
        title.setLayoutY(150);
        title.setStyle("-fx-effect: dropshadow(gaussian, #2c3e50, 15, 0.6, 3, 3);");

        Text subtitle = new Text("DoorDash Energy Chase");
        subtitle.setFont(Font.font("Arial", 24));
        subtitle.setFill(Color.web("#f1c40f"));
        subtitle.setLayoutX(470);
        subtitle.setLayoutY(200);
        subtitle.setStyle("-fx-effect: dropshadow(gaussian, #000000, 5, 0.5, 1, 1);");

        pane.getChildren().addAll(title, subtitle);

        if (startButton != null) {
            startButton.setStyle(
                    "-fx-background-color: linear-gradient(to right, #5dade2, #8e44ad);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 24px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 40;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, #2c3e50, 20, 0.8, 0, 4);"
            );
            startButton.setText("🚪 ENTER DoorDash Game 🚪");
            startButton.setPrefWidth(350);
            startButton.setPrefHeight(80);
            startButton.setLayoutX(465);
            startButton.setLayoutY(500);

            startButton.setOnMouseEntered(e -> {
                startButton.setStyle(
                        "-fx-background-color: linear-gradient(to right, #6c5ce7, #e84393);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 25px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 40;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #e94560, 25, 0.9, 0, 5);"
                );
                startButton.setScaleX(1.05);
                startButton.setScaleY(1.05);
            });

            startButton.setOnMouseExited(e -> {
                startButton.setStyle(
                        "-fx-background-color: linear-gradient(to right, #5dade2, #8e44ad);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 24px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 40;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #2c3e50, 20, 0.8, 0, 4);"
                );
                startButton.setScaleX(1.0);
                startButton.setScaleY(1.0);
            });

            pane.getChildren().add(startButton);
        }
    }
}