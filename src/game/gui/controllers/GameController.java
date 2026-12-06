package game.gui.controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class GameController {

    private Stage stage;
    private Parent root;
    private Scene scene;
    private String selectedSide;

    @FXML
    private ImageView image;

    @FXML
    private AnchorPane rootPane;

    @FXML
    public void initialize() {
        System.out.println("🎮 GameController initialized - Choose your monster! 🎮");

        if (rootPane != null) {
            setupMonstersIncTheme();
        }
    }

    private void setupMonstersIncTheme() {
        Button scarerButton = null;
        Button laugherButton = null;
        for (Node node : rootPane.getChildren()) {
            if (node instanceof Button) {
                if (((Button) node).getText().equals("SCARER")) {
                    scarerButton = (Button) node;
                } else if (((Button) node).getText().equals("LAUGHER")) {
                    laugherButton = (Button) node;
                }
            }
        }
        rootPane.getChildren().clear();
        rootPane.setStyle(
                "-fx-background-image: url('/game/gui/views/monsters_inc_monsters.jpg');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center;" +
                        "-fx-background-repeat: no-repeat;" +
                        "-fx-background-color: linear-gradient(to bottom, #1a472a, #0d2818);"
        );

        Text title = new Text("CHOOSE YOUR MONSTER");
        title.setFont(Font.font("Impact", 50));
        title.setFill(Color.web("#5dade2"));
        title.setStroke(Color.web("#8e44ad"));
        title.setStrokeWidth(2);
        title.setLayoutX(420);
        title.setLayoutY(150);
        title.setStyle("-fx-effect: dropshadow(gaussian, #2c3e50, 15, 0.6, 3, 3);");

        Text subtitle = new Text("Which side will you join?");
        subtitle.setFont(Font.font("Arial", 20));
        subtitle.setFill(Color.web("#f1c40f"));
        subtitle.setLayoutX(530);
        subtitle.setLayoutY(200);
        subtitle.setStyle("-fx-effect: dropshadow(gaussian, #000000, 5, 0.5, 1, 1);");

        rootPane.getChildren().addAll(title, subtitle);

        if (scarerButton != null) {
            scarerButton.setStyle(
                    "-fx-background-color: linear-gradient(to right, #8e44ad, #9b59b6);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 22px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 30;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, #6c3483, 15, 0.7, 0, 3);"
            );
            scarerButton.setText("👹 SCARER 👹");
            scarerButton.setPrefWidth(250);
            scarerButton.setPrefHeight(70);
            scarerButton.setLayoutX(250);
            scarerButton.setLayoutY(450);

            Button finalScarerButton = scarerButton;
            scarerButton.setOnMouseEntered(e -> {
                finalScarerButton.setStyle(
                        "-fx-background-color: linear-gradient(to right, #9b59b6, #a569bd);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 22px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 30;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #8e44ad, 20, 0.8, 0, 4);"
                );
                finalScarerButton.setScaleX(1.05);
                finalScarerButton.setScaleY(1.05);
            });

            Button finalScarerButton1 = scarerButton;
            scarerButton.setOnMouseExited(e -> {
                finalScarerButton1.setStyle(
                        "-fx-background-color: linear-gradient(to right, #8e44ad, #9b59b6);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 22px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 30;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #6c3483, 15, 0.7, 0, 3);"
                );
                finalScarerButton1.setScaleX(1.0);
                finalScarerButton1.setScaleY(1.0);
            });

            rootPane.getChildren().add(scarerButton);
        }

        if (laugherButton != null) {
            laugherButton.setStyle(
                    "-fx-background-color: linear-gradient(to right, #27ae60, #2ecc71);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 22px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 30;" +
                            "-fx-cursor: hand;" +
                            "-fx-effect: dropshadow(gaussian, #1e8449, 15, 0.7, 0, 3);"
            );
            laugherButton.setText("😄 LAUGHER 😄");
            laugherButton.setPrefWidth(250);
            laugherButton.setPrefHeight(70);
            laugherButton.setLayoutX(780);
            laugherButton.setLayoutY(450);

            Button finalLaugherButton1 = laugherButton;
            laugherButton.setOnMouseEntered(e -> {
                finalLaugherButton1.setStyle(
                        "-fx-background-color: linear-gradient(to right, #2ecc71, #58d68d);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 22px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 30;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #27ae60, 20, 0.8, 0, 4);"
                );
                finalLaugherButton1.setScaleX(1.05);
                finalLaugherButton1.setScaleY(1.05);
            });

            Button finalLaugherButton = laugherButton;
            laugherButton.setOnMouseExited(e -> {
                finalLaugherButton.setStyle(
                        "-fx-background-color: linear-gradient(to right, #27ae60, #2ecc71);" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 22px;" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 30;" +
                                "-fx-cursor: hand;" +
                                "-fx-effect: dropshadow(gaussian, #1e8449, 15, 0.7, 0, 3);"
                );
                finalLaugherButton.setScaleX(1.0);
                finalLaugherButton.setScaleY(1.0);
            });

            rootPane.getChildren().add(laugherButton);
        }
    }

    public void switchToMain2(ActionEvent actionEvent) throws IOException {
        Button clickedButton = (Button) actionEvent.getSource();
        selectedSide = clickedButton.getText().replaceAll("[^A-Z]", "");
        System.out.println("Side: " + selectedSide);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/game/gui/views/main2.fxml"));
        root = loader.load();

        GameController2 gameController2 = loader.getController();
        gameController2.setSelectedSide(selectedSide);

        stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}