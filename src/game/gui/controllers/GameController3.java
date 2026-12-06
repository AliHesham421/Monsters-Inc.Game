package game.gui.controllers;

import game.engine.Constants;
import game.engine.Game;
import game.engine.Role;
import game.engine.cards.Card;
import game.engine.cells.ContaminationSock;
import game.engine.cells.ConveyorBelt;
import game.engine.cells.DoorCell;
import game.engine.cells.MonsterCell;
import game.engine.dataloader.DataLoader;
import game.engine.exceptions.InvalidMoveException;
import game.engine.exceptions.OutOfEnergyException;
import game.engine.monsters.Dasher;
import game.engine.monsters.Dynamo;
import game.engine.monsters.MultiTasker;
import game.engine.monsters.Schemer;
import game.engine.monsters.Monster;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;
import java.util.*;

public class GameController3 {

    @FXML private GridPane gameGrid;
    @FXML private Button powerUp;
    @FXML private Button endTurnButton;
    private ImageView playerMonsterImage;
    private ImageView opponentMonsterImage;
    private Pane[][] cellPanes = new Pane[10][10];
    @FXML private Button restartButton;

    @FXML private Pane winScreenPane;
    @FXML private Label winnerNameLabel;
    @FXML private Label winnerEnergyLabel;
    @FXML private Label winnerPositionLabel;
    @FXML private Label winnerRoleLabel;
    @FXML private Label opponentFinalNameLabel;
    @FXML private Label opponentFinalEnergyLabel;
    @FXML private Label opponentFinalPositionLabel;
    @FXML private Button returnToStartButton;

    private Image unavailableDoorImage = null;
    private Image scarerDoorImage      = null;
    private Image laugherDoorImage     = null;

    private final Set<Integer> activatedDoorPositions = new HashSet<>();

    private boolean powerUpUsedThisTurn = false;

    @FXML private Button rollDiceButton;
    @FXML private ImageView diceImage;
    @FXML private ImageView powerUpImage;
    @FXML private ImageView cardImage;
    @FXML private Label resultLabel;

    @FXML private Label playerNameLabel;
    @FXML private Label playerTypeLabel;
    @FXML private Label playerEnergyLabel;
    @FXML private Label playerPositionLabel;
    @FXML private Label playerShieldLabel;
    @FXML private Label playerFrozenLabel;
    @FXML private Label playerOriginalRoleLabel;
    @FXML private Label playerConfusionLabel;
    @FXML private Label playerSpecialLabel;

    @FXML private Label opponentNameLabel;
    @FXML private Label opponentTypeLabel;
    @FXML private Label opponentEnergyLabel;
    @FXML private Label opponentPositionLabel;
    @FXML private Label opponentShieldLabel;
    @FXML private Label opponentFrozenLabel;
    @FXML private Label opponentOriginalRoleLabel;
    @FXML private Label opponentConfusionLabel;
    @FXML private Label opponentSpecialLabel;

    @FXML private Label turnLabel;
    @FXML private Label winLabel;

    @FXML private Label doorenergyLabel;
    @FXML private Label doorenergyLabel1;
    @FXML private Label doorenergyLabel2;
    @FXML private Label doorenergyLabel3;
    @FXML private Label doorenergyLabel4;
    @FXML private Label doorenergyLabel5;
    @FXML private Label doorenergyLabel6;
    @FXML private Label doorenergyLabel7;
    @FXML private Label doorenergyLabel8;
    @FXML private Label doorenergyLabel9;
    @FXML private Label doorenergyLabel10;
    @FXML private Label doorenergyLabel11;
    @FXML private Label doorenergyLabel12;
    @FXML private Label doorenergyLabel13;
    @FXML private Label doorenergyLabel14;
    @FXML private Label doorenergyLabel15;
    @FXML private Label doorenergyLabel16;
    @FXML private Label doorenergyLabel17;
    @FXML private Label doorenergyLabel18;
    @FXML private Label doorenergyLabel19;
    @FXML private Label doorenergyLabel20;
    @FXML private Label doorenergyLabel21;
    @FXML private Label doorenergyLabel22;
    @FXML private Label doorenergyLabel23;
    @FXML private Label doorenergyLabel24;
    @FXML private Label doorenergyLabel25;
    @FXML private Label doorenergyLabel26;
    @FXML private Label doorenergyLabel27;
    @FXML private Label doorenergyLabel28;
    @FXML private Label doorenergyLabel29;
    @FXML private Label doorenergyLabel30;
    @FXML private Label doorenergyLabel31;
    @FXML private Label doorenergyLabel32;
    @FXML private Label doorenergyLabel33;
    @FXML private Label doorenergyLabel34;
    @FXML private Label doorenergyLabel35;
    @FXML private Label doorenergyLabel36;
    @FXML private Label doorenergyLabel37;
    @FXML private Label doorenergyLabel38;
    @FXML private Label doorenergyLabel39;
    @FXML private Label doorenergyLabel40;
    @FXML private Label doorenergyLabel41;
    @FXML private Label doorenergyLabel42;
    @FXML private Label doorenergyLabel43;
    @FXML private Label doorenergyLabel44;
    @FXML private Label doorenergyLabel45;
    @FXML private Label doorenergyLabel46;
    @FXML private Label doorenergyLabel47;
    @FXML private Label doorenergyLabel48;

    @FXML private Label currentLabel1;
    @FXML private Label currentLabel2;
    @FXML private Label currentRole1;
    @FXML private Label currentRole2;
    @FXML private Label Role1;
    @FXML private Label Role2;
    @FXML private Label skipLabel;
    @FXML private Label cardLabel;

    private Game game;
    private String selectedSide;
    @FXML private Pane rootPane;

    public GameController3() throws IOException {}

    private int[] linearToBoard(int position) {
        int row = position / 10;
        int col = position % 10;
        if (row % 2 == 1) col = 9 - col;
        return new int[]{row, col};
    }

    private int boardToLinear(int row, int col) {
        return row * 10 + ((row % 2 == 1) ? (9 - col) : col);
    }

    private int[] linearToGridPosition(int position) {
        int[] b = linearToBoard(position);
        return new int[]{9 - b[0], b[1]};
    }

    private boolean isValidGrid(int[] pos) {
        return pos[0] >= 0 && pos[0] < 10 && pos[1] >= 0 && pos[1] < 10;
    }

    private String getMonsterType(Monster m) {
        if (m instanceof Dasher)      return "Dasher";
        if (m instanceof Dynamo)      return "Dynamo";
        if (m instanceof MultiTasker) return "MultiTasker";
        if (m instanceof Schemer)     return "Schemer";
        return "Unknown";
    }

    private String getSpecialStatus(Monster m) {
        if (m instanceof Dasher) {
            int turns = ((Dasher) m).getMomentumTurns();
            return turns > 0 ? "⚡ Momentum: " + turns + " turns left" : "Momentum: inactive";
        }
        if (m instanceof MultiTasker) {
            int turns = ((MultiTasker) m).getNormalSpeedTurns();
            return turns > 0 ? "🎯 Focus Mode: " + turns + " turns left" : "Focus: inactive";
        }
        return "";
    }

    public void setSelectedSide(String side) {
        this.selectedSide = side;
        System.out.println("Selected side: " + side);
        try {
            Role playerRole = side.equals("SCARER") ? Role.SCARER : Role.LAUGHER;
            game = new Game(playerRole);
            System.out.println("Player: "   + game.getPlayer().getName());
            System.out.println("Opponent: " + game.getOpponent().getName());

            for (DoorCell dc : game.getBoard().getDoorCellls()) dc.setActivated(false);
            activatedDoorPositions.clear();
            powerUpUsedThisTurn = false;

            loadDoorImages();

            javafx.application.Platform.runLater(() -> {
                storeCellReferences();
                addBeltImages();
                addDoorImages();
                addMonsterCellLabels();
                updateMonsterPositions();
            });

            updateUI();
        } catch (IOException e) {
            System.err.println("Error initializing game: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadDoorImages() {
        if (scarerDoorImage == null) {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/scarerdoor.png");
            if (s == null) s = getClass().getResourceAsStream("/game/gui/game/gui/views/door.png");
            if (s != null) try { scarerDoorImage = new Image(s); } catch (Exception e) { System.err.println(e.getMessage()); }
        }
        if (laugherDoorImage == null) {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/laugherdoor.png");
            if (s == null) s = getClass().getResourceAsStream("/game/gui/game/gui/views/door.png");
            if (s != null) try { laugherDoorImage = new Image(s); } catch (Exception e) { System.err.println(e.getMessage()); }
        }
        if (unavailableDoorImage == null) {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/unavaivlabledoor.png");
            if (s != null) try { unavailableDoorImage = new Image(s); } catch (Exception e) { System.err.println(e.getMessage()); }
            else System.out.println("❌ unavaivlabledoor.png not found");
        }
    }

    @FXML
    public void initialize() {
        System.out.println("GameController3 initialized");
        if (rootPane != null)
            rootPane.setStyle(
                    "-fx-background-image:url('/game/gui/views/monsters_inc_monsters.jpg');" +
                            "-fx-background-size:cover;-fx-background-position:center;" +
                            "-fx-background-repeat:no-repeat;" +
                            "-fx-background-color:linear-gradient(to bottom,#1a472a,#0d2818);");

        if (rollDiceButton != null) { rollDiceButton.setOpacity(0.0); rollDiceButton.setStyle("-fx-cursor:hand;"); }
        if (cardImage != null) cardImage.setVisible(false);
        if (winScreenPane  != null) winScreenPane.setVisible(false);

        setupMonsterImages();
        javafx.application.Platform.runLater(this::setupKeyboardShortcuts);
        javafx.application.Platform.runLater(() -> {
            storeCellReferences();
            addBeltImages();
            addDoorImages();
            addMonsterCellLabels();
        });
        setDiceImage();
        setPowerUpImage();
    }

    private void setupMonsterImages() {
        try {
            java.io.InputStream s1 = getClass().getResourceAsStream("/game/gui/views/monster.png");
            if (s1 != null) {
                playerMonsterImage = new ImageView(new Image(s1));
                playerMonsterImage.setFitHeight(40); playerMonsterImage.setFitWidth(40);
                playerMonsterImage.setPreserveRatio(true);
            }
            java.io.InputStream s2 = getClass().getResourceAsStream("/game/gui/views/opponentMonster.png");
            if (s2 != null) {
                opponentMonsterImage = new ImageView(new Image(s2));
                opponentMonsterImage.setFitHeight(40); opponentMonsterImage.setFitWidth(40);
                opponentMonsterImage.setPreserveRatio(true);
            }
        } catch (Exception e) { System.err.println("Error loading monster images: " + e.getMessage()); }
    }

    private void updateMonsterPositions() {
        if (game == null || gameGrid == null) return;
        for (int r = 0; r < 10; r++)
            for (int c = 0; c < 10; c++)
                if (cellPanes[r][c] != null)
                    cellPanes[r][c].getChildren().removeIf(n -> n == playerMonsterImage || n == opponentMonsterImage);

        int[] pg = linearToGridPosition(game.getPlayer().getPosition());
        if (isValidGrid(pg) && cellPanes[pg[0]][pg[1]] != null && playerMonsterImage != null) {
            playerMonsterImage.setLayoutX(5); playerMonsterImage.setLayoutY(5);
            cellPanes[pg[0]][pg[1]].getChildren().add(playerMonsterImage);
        }
        int[] og = linearToGridPosition(game.getOpponent().getPosition());
        if (isValidGrid(og) && cellPanes[og[0]][og[1]] != null && opponentMonsterImage != null) {
            opponentMonsterImage.setLayoutX(25); opponentMonsterImage.setLayoutY(5);
            cellPanes[og[0]][og[1]].getChildren().add(opponentMonsterImage);
        }
    }

    private void addDoorImages() {
        if (game == null) return;
        loadDoorImages();

        for (DoorCell dc : game.getBoard().getDoorCellls()) {
            int pos = getDoorPosition(dc);
            if (pos == -1 || pos == 99) continue;

            int[] gp = linearToGridPosition(pos);
            if (!isValidGrid(gp) || cellPanes[gp[0]][gp[1]] == null) continue;

            Pane cell = cellPanes[gp[0]][gp[1]];

            boolean alreadyHasImage = cell.getChildren().stream()
                    .anyMatch(n -> n instanceof ImageView
                            && n != playerMonsterImage
                            && n != opponentMonsterImage);
            if (alreadyHasImage) continue;

            Image doorImg = (dc.getRole() == Role.SCARER) ? scarerDoorImage : laugherDoorImage;
            if (doorImg == null) continue;

            ImageView iv = new ImageView(doorImg);
            iv.setId("doorImg_" + pos);
            iv.setFitWidth(55); iv.setFitHeight(55);
            iv.setPreserveRatio(true);
            iv.setLayoutX(7); iv.setLayoutY(7);
            cell.getChildren().add(iv);

            Label badge = new Label(dc.getRole() == Role.SCARER ? "S" : "L");
            badge.setStyle("-fx-font-size:8px;-fx-font-weight:bold;-fx-text-fill:"
                    + (dc.getRole() == Role.SCARER ? "#4fc3f7" : "#fff176") + ";");
            badge.setLayoutX(2); badge.setLayoutY(2);
            cell.getChildren().add(badge);
        }
    }

    private void markDoorUnavailableNow(int logicalPosition) {
        if (logicalPosition == 99) return;

        if (activatedDoorPositions.contains(logicalPosition)) return;
        activatedDoorPositions.add(logicalPosition);
        loadDoorImages();
        if (unavailableDoorImage == null) {
            showErrorPopup("Door Image Error", "Cannot mark door at position " + logicalPosition + " as unavailable — unavaivlabledoor.png is missing.");
            return;
        }

        int[] gridPos = linearToGridPosition(logicalPosition);
        if (!isValidGrid(gridPos) || cellPanes[gridPos[0]][gridPos[1]] == null) {
            showErrorPopup("Door Cell Error", "Cannot find grid cell for door at position " + logicalPosition + ".");
            return;
        }
        Pane cell = cellPanes[gridPos[0]][gridPos[1]];
        String doorImgId = "doorImg_" + logicalPosition;

        ImageView target = null;
        for (Node ch : cell.getChildren()) {
            if (ch instanceof ImageView
                    && ch != playerMonsterImage
                    && ch != opponentMonsterImage) {
                if (doorImgId.equals(ch.getId())) { target = (ImageView) ch; break; }
                if (target == null) target = (ImageView) ch;
            }
        }

        if (target != null) {
            target.setImage(unavailableDoorImage);
        } else {
            ImageView iv = new ImageView(unavailableDoorImage);
            iv.setId(doorImgId);
            iv.setFitWidth(55); iv.setFitHeight(55); iv.setPreserveRatio(true);
            iv.setLayoutX(7); iv.setLayoutY(7);
            cell.getChildren().add(iv);
        }

        for (Node ch : cell.getChildren()) {
            if (ch instanceof Label
                    && String.valueOf(logicalPosition).equals(((Label) ch).getText())) {
                ((Label) ch).setText("USED");
                ((Label) ch).setTextFill(Color.RED);
                ((Label) ch).setStyle("-fx-font-size:9px;-fx-font-weight:bold;");
                break;
            }
        }
        applyFlash(logicalPosition, "gold");
    }

    private int getDoorPosition(DoorCell doorCell) {
        for (int row = 0; row < 10; row++)
            for (int col = 0; col < 10; col++)
                if (game.getBoard().getBoardCells()[row][col] == doorCell)
                    return boardToLinear(row, col);
        return -1;
    }

    private void addMonsterCellLabels() {
        if (game == null) return;
        for (int pos : Constants.MONSTER_CELL_INDICES) {
            int[] gp = linearToGridPosition(pos);
            if (!isValidGrid(gp) || cellPanes[gp[0]][gp[1]] == null) continue;

            Pane cell = cellPanes[gp[0]][gp[1]];
            int[] bIdx = linearToBoard(pos);
            Object c = game.getBoard().getBoardCells()[bIdx[0]][bIdx[1]];
            if (!(c instanceof MonsterCell)) continue;

            Monster stationed = ((MonsterCell) c).getCellMonster();
            String shortName = stationed.getName().split(" ")[0];

            Label nameLbl = new Label(shortName);
            nameLbl.setStyle("-fx-font-size:7px;-fx-font-weight:bold;-fx-text-fill:#ff9800;"
                    + "-fx-background-color:rgba(0,0,0,0.5);-fx-padding:1;");
            nameLbl.setLayoutX(2);
            nameLbl.setLayoutY(48);
            cell.getChildren().add(nameLbl);
        }
    }

    private void storeCellReferences() {
        if (gameGrid == null) return;
        for (Node node : gameGrid.getChildren()) {
            Integer col = GridPane.getColumnIndex(node);
            Integer row = GridPane.getRowIndex(node);
            if (col != null && row != null && node instanceof Pane)
                cellPanes[row][col] = (Pane) node;
        }
    }

    private static boolean contains(int[] arr, int number) {
        for (int e : arr) if (e == number) return true;
        return false;
    }

    @FXML
    public void handleEndTurn(ActionEvent event) {
        if (game == null) { showErrorPopup("Game Error", "Game not initialized!"); return; }
        if (checkWin()) return;
        game.getSwitchTurn();
        powerUpUsedThisTurn = false;
        try { updateUI(); } catch (IOException e) { e.printStackTrace(); }
        if (skipLabel != null)
            skipLabel.setText("🔄 Turn ended! " + game.getCurrent().getName() + "'s turn now.");
    }

    private void setupKeyboardShortcuts() {
        if (rollDiceButton == null) return;
        Scene scene = rollDiceButton.getScene();
        if (scene == null) return;
        scene.setOnKeyPressed(event -> {
            if ("W".equals(event.getCode().toString())) triggerWinCondition();
            if ("E".equals(event.getCode().toString())) {
                Monster cur = game.getCurrent();
                int old = cur.getEnergy();
                cur.alterEnergy(150);
                try {
                    updateUI(); updateMonsterPositions();
                    if (skipLabel != null) skipLabel.setText("⚡ Debug: " + cur.getName() + " +150");
                    showPopupMessage("DEBUG", cur.getName() + ": " + old + " → " + cur.getEnergy());
                    if (cur.getPosition() == 99 && cur.getEnergy() >= Constants.WINNING_ENERGY)
                        showWinScreen(cur, cur == game.getPlayer() ? game.getOpponent() : game.getPlayer());
                } catch (IOException e) { e.printStackTrace(); }
            }
        });
    }

    private void triggerWinCondition() {
        if (game == null) return;
        Monster cur = game.getCurrent();
        cur.setPosition(99); cur.alterEnergy(Constants.WINNING_ENERGY + 500);
        try {
            updateUI(); updateMonsterPositions();
            showPopupMessage("DEBUG", cur.getName() + " → cell 99 / energy boosted");
            checkWin();
        } catch (IOException e) { e.printStackTrace(); }
    }

    private boolean checkWin() {
        Monster winner = game.getWinner();
        if (winner != null) {
            Monster loser = (winner == game.getPlayer()) ? game.getOpponent() : game.getPlayer();
            showWinScreen(winner, loser);
            return true;
        }
        return false;
    }

    private void showWinScreen(Monster winner, Monster loser) {
        if (gameGrid != null) gameGrid.setVisible(false);
        if (rollDiceButton != null) rollDiceButton.setDisable(true);
        if (powerUp != null) powerUp.setDisable(true);
        if (endTurnButton != null) endTurnButton.setDisable(true);
        if (winScreenPane != null) { winScreenPane.setVisible(true); winScreenPane.toFront(); }

        if (winnerNameLabel != null) {
            winnerNameLabel.setText(winner.getName());
            winnerNameLabel.setStyle("-fx-font-size:28px;-fx-font-weight:bold;-fx-text-fill:#FFD700;");
        }
        if (winnerRoleLabel != null)
            winnerRoleLabel.setText("Role: " + winner.getOriginalRole() + "  |  Type: " + getMonsterType(winner));

        if (winnerEnergyLabel != null) winnerEnergyLabel.setText("Energy: " + winner.getEnergy());
        if (winnerPositionLabel != null) winnerPositionLabel.setText("Position: " + winner.getPosition());
        if (opponentFinalNameLabel != null) opponentFinalNameLabel.setText(loser.getName());
        if (opponentFinalEnergyLabel != null) opponentFinalEnergyLabel.setText("Energy: " + loser.getEnergy());
        if (opponentFinalPositionLabel != null) opponentFinalPositionLabel.setText("Position: " + loser.getPosition());
    }

    @FXML
    public void handleReturnToStart(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/game/gui/views/front.fxml"));
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root)); stage.setTitle("My Game"); stage.show();
    }

    @FXML
    public void handleRollDice(ActionEvent event) {
        addDiceClickEffect();
        try {
            if (game == null) { showErrorPopup("Game Error", "Game not initialized!"); return; }
            if (checkWin()) return;

            if (cardImage != null) { cardImage.setVisible(false); cardImage.setImage(null); }
            if (cardLabel != null) cardLabel.setText("");

            Monster movingMonster  = game.getCurrent();
            Monster waitingMonster = game.getCurrentOpponent1();
            int posBeforeMove = movingMonster.getPosition();
            int energyBefore = movingMonster.getEnergy();
            int opponentEnergyBefore = waitingMonster.getEnergy();
            boolean shieldedBefore = movingMonster.isShielded();

            int deckSizeBefore = game.getBoard().getCards().size();

            int diceValue = game.playTurn();
            updateDiceImage(diceValue);

            if (diceValue == 0) {
                updateMonsterPositions();
                updateUI();
                powerUpUsedThisTurn = false;
                showPopupMessage("Turn Skipped! ❄️",
                        movingMonster.getName() + " was FROZEN and had to skip their turn!\n"
                                + "The freeze effect has been removed.");
                if (skipLabel != null)
                    skipLabel.setText("❄️ " + movingMonster.getName() + " was frozen — turn skipped!");
                return;
            }

            int newPos = movingMonster.getPosition();
            int energyChange = movingMonster.getEnergy() - energyBefore;
            int opponentEnergyChange = waitingMonster.getEnergy() - opponentEnergyBefore;
            int deckSizeAfter = game.getBoard().getCards().size();

            System.out.println(movingMonster.getName() + " moved " + posBeforeMove + " → " + newPos + "  energy Δ=" + energyChange + "  dice=" + diceValue);

            int[] bIdx    = linearToBoard(newPos);
            Object landed = game.getBoard().getBoardCells()[bIdx[0]][bIdx[1]];

            if (landed instanceof DoorCell) {
                if (newPos == 99) {
                    if (skipLabel != null) skipLabel.setText("🏁 Reached the final cell!");
                } else if (!activatedDoorPositions.contains(newPos)) {
                    markDoorUnavailableNow(newPos);
                    DoorCell dc = (DoorCell) landed;
                    String roleStr = dc.getRole().toString();

                    String shieldMsg = (shieldedBefore && !movingMonster.isShielded() && energyChange == 0) ? "\n🛡️ Shield blocked the energy loss!" : "";

                    String energyMsg = "Energy change: " + (energyChange >= 0 ? "+" : "") + energyChange;
                    if (opponentEnergyChange != 0)
                        energyMsg += "\nOpponent energy change: " + (opponentEnergyChange >= 0 ? "+" : "") + opponentEnergyChange;

                    if (skipLabel != null)
                        skipLabel.setText("🚪 " + movingMonster.getName()
                                + " used " + roleStr + " door! " + energyMsg + shieldMsg);
                } else {
                    if (skipLabel != null)
                        skipLabel.setText("🚪 Door at " + newPos + " already used — no effect.");
                    showPopupMessage("Door Already Used", "This door has already been activated and cannot be used again.");
                }
                applyFlash(newPos, "gold");
            }

            else if (landed instanceof ConveyorBelt) {
                int movement = newPos - posBeforeMove;
                String dir = movement > 0 ? "forward ▶" : "◀ backward";
                flashBeltCell(newPos);
                if (skipLabel != null)
                    skipLabel.setText("⚙️ " + movingMonster.getName()
                            + " pushed " + dir + " to " + newPos + "!");
                showPopupMessage("Conveyor Belt ⚙️", movingMonster.getName() + " was pushed " + dir + " to position " + newPos + "!");
            }

            else if (landed instanceof ContaminationSock) {
                String shieldMsg = (shieldedBefore && !movingMonster.isShielded() && energyChange == 0)
                        ? "\n🛡️ Shield blocked the energy loss!" : "";
                flashCell(newPos);
                if (skipLabel != null)
                    skipLabel.setText("🧦 " + movingMonster.getName()
                            + " hit Contamination Sock! Energy: "
                            + (energyChange >= 0 ? "+" : "") + energyChange + shieldMsg);
                showPopupMessage("Contamination Sock 🧦",
                        movingMonster.getName() + " → pos " + newPos
                                + "\nEnergy change: " + (energyChange >= 0 ? "+" : "") + energyChange
                                + shieldMsg);
            }

            else if (landed instanceof MonsterCell) {
                MonsterCell mc   = (MonsterCell) landed;
                Monster cellMon  = mc.getCellMonster();
                boolean friendly = (cellMon.getRole() == movingMonster.getRole());

                String shieldMsg = (shieldedBefore && !movingMonster.isShielded())
                        ? "\n🛡️ Shield blocked the energy loss!" : "";

                String msg;
                if (friendly) {
                    msg = "✨ Ally " + cellMon.getName() + " (" + getMonsterType(cellMon)
                            + ") gave a power-up!";
                } else if (shieldedBefore && !movingMonster.isShielded()) {
                    msg = "🛡️ Shield blocked attack from " + cellMon.getName() + "!" + shieldMsg;
                } else if (energyChange < 0) {
                    msg = "⚡ Lost " + Math.abs(energyChange) + " energy vs "
                            + cellMon.getName() + " (" + getMonsterType(cellMon) + ")!";
                } else {
                    msg = "⚡ Encountered " + cellMon.getName() + " — no energy change.";
                }
                flashMonsterCell(newPos);
                if (skipLabel != null) skipLabel.setText(msg);
                showPopupMessage("Monster Cell", msg);
            }

            if (contains(Constants.CARD_CELL_INDICES, newPos)) {
                if (deckSizeBefore != deckSizeAfter) {
                    displayCardEffect(energyChange, opponentEnergyChange, movingMonster, waitingMonster, newPos);
                } else {
                    if (cardLabel != null) cardLabel.setText("🃏 Card Cell!");
                }
                if (checkWin()) return;
                new Timeline(new KeyFrame(Duration.seconds(3), e -> {
                    if (cardImage != null) { cardImage.setVisible(false); cardImage.setImage(null); }
                })).play();
            }

            updateMonsterPositions();
            updateUI();
            powerUpUsedThisTurn = false;
            checkWin();

        } catch (InvalidMoveException e) {
            if (resultLabel != null) resultLabel.setText("Invalid move: " + e.getMessage());
            showErrorPopup("Invalid Move", e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            showErrorPopup("Game Error", "An error occurred: " + e.getMessage());
        }
    }

    private void displayCardEffect(int energyChange, int opponentEnergyChange,
                                   Monster mover, Monster waiter, int pos) {
        String imgPath = "";
        String msg;

        if (mover.getPosition() == 0) {
            imgPath = "/game/gui/views/over.png";
            msg = "☣️ Contamination Code! " + mover.getName() + " sent back to start!";
        } else if (waiter.getPosition() == 0) {
            imgPath = "/game/guiviews/over.png";
            msg = "☣️ 2319 Alert! " + waiter.getName() + " sent back to start!";
        } else if (mover.isShielded()) {
            imgPath = "/game/gui/views/shield.png";
            msg = "🛡️ Super Shield! " + mover.getName() + " is now protected!";
        } else if (mover.isConfused() || waiter.isConfused()) {
            imgPath = "/game/gui/views/confusion1.png";
            int turns = Math.max(mover.getConfusionTurns(), waiter.getConfusionTurns());
            msg = "🌀 Confusion! Both confused for " + turns + " turns!";
        } else if (energyChange > 0 && opponentEnergyChange < 0) {
            imgPath = "/game/gui/views/steal.png";
            msg = "💰 Energy Steal! Took " + energyChange + " energy from opponent!";
        } else if (mover.getPosition() != pos) {
            imgPath = "/game/gui/views/swap.png";
            msg = "🎴 Position Swap! Moved to " + mover.getPosition() + "!";
            updateMonsterPositions();
        } else {
            msg = "🃏 Card drawn! Effect applied.";
        }

        if (!imgPath.isEmpty()) {
            java.io.InputStream is = getClass().getResourceAsStream(imgPath);
            if (is != null && cardImage != null) {
                cardImage.setImage(new Image(is));
                cardImage.setVisible(true);
            }
        }
        if (cardLabel  != null) cardLabel.setText(msg);
        if (skipLabel  != null) skipLabel.setText(msg);
        showPopupMessage("Card Drawn! 🃏", msg);
    }

    private void updateWinProgress() {
        if (game == null || skipLabel == null) return;
        Monster p = game.getPlayer(), o = game.getOpponent();
        if (p.getPosition() == Constants.WINNING_POSITION)
            skipLabel.setText(p.getEnergy() >= Constants.WINNING_ENERGY ? "🎯 " + p.getName() + " can win NOW!" : "🎯 " + p.getName() + " at 99! Needs " + (Constants.WINNING_ENERGY - p.getEnergy()) + " more energy.");
        else if (o.getPosition() == Constants.WINNING_POSITION)
            skipLabel.setText(o.getEnergy() >= Constants.WINNING_ENERGY ? "🎯 " + o.getName() + " can win NOW!" : "🎯 " + o.getName() + " at 99! Needs " + (Constants.WINNING_ENERGY - o.getEnergy()) + " more energy.");
    }

    private void addBeltImages() {
        int[] beltPos = Constants.CONVEYOR_CELL_INDICES;
        try {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/belt.jpg");
            if (s == null) { System.out.println("Belt image not found!"); return; }
            Image beltImg = new Image(s);
            for (int pos : beltPos) {
                int[] gp = linearToGridPosition(pos);
                if (!isValidGrid(gp) || cellPanes[gp[0]][gp[1]] == null) continue;
                boolean has = cellPanes[gp[0]][gp[1]].getChildren().stream().anyMatch(n -> n instanceof ImageView && n != playerMonsterImage && n != opponentMonsterImage);
                if (!has) {
                    ImageView iv = new ImageView(beltImg);
                    iv.setFitHeight(55); iv.setFitWidth(55);
                    iv.setPreserveRatio(true); iv.setLayoutX(7); iv.setLayoutY(7);
                    cellPanes[gp[0]][gp[1]].getChildren().add(iv);
                }
            }
        } catch (Exception e) { System.err.println("Error adding belt images: " + e.getMessage()); }
    }

    private void flashCell(int p)        { applyFlash(p, "#9b59b6"); }
    private void flashMonsterCell(int p) { applyFlash(p, "#e74c3c"); }
    private void flashBeltCell(int p)    { applyFlash(p, "#00ffff"); }

    private void applyFlash(int position, String color) {
        int[] gp = linearToGridPosition(position);
        if (!isValidGrid(gp) || cellPanes[gp[0]][gp[1]] == null) return;
        Pane cell   = cellPanes[gp[0]][gp[1]];
        String orig = cell.getStyle();
        cell.setStyle(orig + "-fx-effect:dropshadow(gaussian," + color + ",25,0.9,0,0);");
        new Timeline(new KeyFrame(Duration.millis(200), e -> cell.setStyle(orig))).play();
    }

    @FXML
    public void handlePowerUp(ActionEvent event) {
        if (game == null) return;
        try {
            if (powerUpUsedThisTurn) {
                showErrorPopup("Power-up Unavailable",
                        "You already used your power-up this turn!\nWait for the next turn.");
                return;
            }
            game.usePowerup();
            powerUpUsedThisTurn = true;
            updateUI();
            if (resultLabel != null) resultLabel.setText("Power-up used!");
            showPopupMessage("Power-up Activated! ⚡", game.getCurrent().getName() + " (" + getMonsterType(game.getCurrent()) + ") used their power-up!");
            new Timeline(new KeyFrame(Duration.millis(1500),
                    e -> { if (resultLabel != null) resultLabel.setText(""); })).play();
        } catch (OutOfEnergyException e) {
            if (resultLabel != null) resultLabel.setText("Out of Energy!");
            showErrorPopup("Out of Energy", "Not enough energy to use the power-up!\n" + "Required: " + Constants.POWERUP_COST + "\nCurrent: " + game.getCurrent().getEnergy());
        } catch (IOException e) {
            if (resultLabel != null) resultLabel.setText("Error.");
            showErrorPopup("Error", e.getMessage());
        }
    }

    private void updateUI() throws IOException {
        if (game == null) return;
        List<DoorCell> doorCells = game.getBoard().getDoorCellls();
        Map<Integer, Integer> energyMap    = new HashMap<>();
        Map<Integer, Boolean> activatedMap = new HashMap<>();
        Map<Integer, Role>    roleMap      = new HashMap<>();
        for (DoorCell dc : doorCells) {
            int pos = getDoorPosition(dc);
            if (pos != -1) {
                energyMap.put(pos, dc.getEnergy());
                activatedMap.put(pos, activatedDoorPositions.contains(pos));
                roleMap.put(pos, dc.getRole());
            }
        }
        List<Integer> sorted = new ArrayList<>(energyMap.keySet());
        sorted.sort(Collections.reverseOrder());
        Label[] doors = {
                doorenergyLabel,   doorenergyLabel1,  doorenergyLabel2,  doorenergyLabel3,
                doorenergyLabel4,  doorenergyLabel5,  doorenergyLabel6,  doorenergyLabel7,
                doorenergyLabel8,  doorenergyLabel9,  doorenergyLabel10, doorenergyLabel11,
                doorenergyLabel12, doorenergyLabel13, doorenergyLabel14, doorenergyLabel15,
                doorenergyLabel16, doorenergyLabel17, doorenergyLabel18, doorenergyLabel19,
                doorenergyLabel20, doorenergyLabel21, doorenergyLabel22, doorenergyLabel23,
                doorenergyLabel24, doorenergyLabel25, doorenergyLabel26, doorenergyLabel27,
                doorenergyLabel28, doorenergyLabel29, doorenergyLabel30, doorenergyLabel31,
                doorenergyLabel32, doorenergyLabel33, doorenergyLabel34, doorenergyLabel35,
                doorenergyLabel36, doorenergyLabel37, doorenergyLabel38, doorenergyLabel39,
                doorenergyLabel40, doorenergyLabel41, doorenergyLabel42, doorenergyLabel43,
                doorenergyLabel44, doorenergyLabel45, doorenergyLabel46, doorenergyLabel47,
                doorenergyLabel48
        };
        int li = 0;
        for (int pos : sorted) {
            if (li >= doors.length || doors[li] == null) break;
            Role doorRole = roleMap.getOrDefault(pos, Role.SCARER);
            if (activatedMap.get(pos)) {
                doors[li].setText("USED");
                doors[li].setTextFill(Color.RED);
                doors[li].setStyle("-fx-font-size:10px;-fx-font-weight:bold;");
            } else {
                doors[li].setText(energyMap.get(pos) + " [" + (doorRole == Role.SCARER ? "S" : "L") + "]");
                doors[li].setTextFill(doorRole == Role.SCARER ? Color.LIGHTBLUE : Color.YELLOW);
                doors[li].setStyle("-fx-font-size:10px;-fx-font-weight:bold;");
            }
            li++;
        }
        Monster player   = game.getPlayer();
        Monster opponent = game.getOpponent();
        if (currentLabel1 != null) {
            currentLabel1.setText(game.getCurrent() == player ? "▶ Your Turn"   : "  Your Turn");
            currentLabel2.setText(game.getCurrent() == player ? "  Opponent"    : "▶ Opponent Turn");
        }

        if (currentRole1 != null)
            currentRole1.setText("Original Role: " + player.getOriginalRole());
        if (currentRole2 != null)
            currentRole2.setText("Original Role: " + opponent.getOriginalRole());
        if (Role1 != null)
            Role1.setText("Current Role: " + player.getRole()
                    + (player.isConfused() ? " 🌀 (confused)" : ""));
        if (Role2 != null)
            Role2.setText("Current Role: " + opponent.getRole()
                    + (opponent.isConfused() ? " 🌀 (confused)" : ""));

        if (playerNameLabel!= null) playerNameLabel.setText("Name: " + player.getName());
        if (playerTypeLabel!= null) playerTypeLabel.setText("Type: " + getMonsterType(player));
        if (playerOriginalRoleLabel!= null) playerOriginalRoleLabel.setText("Role: " + player.getOriginalRole());
        if (playerEnergyLabel!= null) playerEnergyLabel.setText("Energy: " + player.getEnergy());
        if (playerPositionLabel!= null) playerPositionLabel.setText("Position: " + player.getPosition());
        if (playerFrozenLabel!= null) playerFrozenLabel.setText("Frozen: " + (player.isFrozen() ? "❄️ YES" : "❌ NO"));
        if (playerShieldLabel!= null) playerShieldLabel.setText("Shield: " + (player.isShielded() ? "🛡️ YES" : "❌ NO"));
        if (playerConfusionLabel!= null) {
            if (player.isConfused())
                playerConfusionLabel.setText("Confused: 🌀 " + player.getConfusionTurns() + " turns left");
            else
                playerConfusionLabel.setText("Confused: ✓ No");
        }
        if (playerSpecialLabel   != null) {
            String special = getSpecialStatus(player);
            playerSpecialLabel.setText(special.isEmpty() ? "" : special);
            playerSpecialLabel.setVisible(!special.isEmpty());
        }

        if (opponentNameLabel!= null) opponentNameLabel.setText("Name: " + opponent.getName());
        if (opponentTypeLabel!= null) opponentTypeLabel.setText("Type: " + getMonsterType(opponent));
        if (opponentOriginalRoleLabel!= null) opponentOriginalRoleLabel.setText("Role: " + opponent.getOriginalRole());
        if (opponentEnergyLabel!= null) opponentEnergyLabel.setText("Energy: " + opponent.getEnergy());
        if (opponentPositionLabel!= null) opponentPositionLabel.setText("Position: " + opponent.getPosition());
        if (opponentFrozenLabel!= null) opponentFrozenLabel.setText("Frozen: " + (opponent.isFrozen() ? "❄️ YES" : "❌ NO"));
        if (opponentShieldLabel!= null) opponentShieldLabel.setText("Shield: " + (opponent.isShielded() ? "🛡️ YES" : "❌ NO"));
        if (opponentConfusionLabel!= null) {
            if (opponent.isConfused())
                opponentConfusionLabel.setText("Confused: 🌀 " + opponent.getConfusionTurns() + " turns left");
            else
                opponentConfusionLabel.setText("Confused: ✓ No");
        }
        if (opponentSpecialLabel   != null) {
            String special = getSpecialStatus(opponent);
            opponentSpecialLabel.setText(special.isEmpty() ? "" : special);
            opponentSpecialLabel.setVisible(!special.isEmpty());
        }

        if (turnLabel != null) turnLabel.setText("Turn: " + game.getCurrent().getName());
        updateWinProgress();
        System.out.println(game.getCurrent().getClass().getName());
    }

    @FXML
    public void handleRestart(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/game/gui/views/main3.fxml"));
        Parent root = loader.load();
        ((GameController3) loader.getController()).setSelectedSide(selectedSide);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root)); stage.show();
    }

    private void showPopupMessage(String title, String message) {
        javafx.scene.control.Alert a = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(message);
        a.getDialogPane().setStyle("-fx-background-color:#1a472a;-fx-font-family:Arial;");
        a.showAndWait();
    }

    private void showErrorPopup(String title, String message) {
        javafx.scene.control.Alert a = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.ERROR);
        a.setTitle(title); a.setHeaderText(null); a.setContentText(message);
        a.getDialogPane().setStyle("-fx-background-color:#2a1a1a;-fx-font-family:Arial;");
        a.showAndWait();
    }

    private void setPowerUpImage() {
        if (powerUpImage == null) return;
        try {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/power.png");
            if (s != null) powerUpImage.setImage(new Image(s));
        } catch (Exception e) { System.err.println(e.getMessage()); }
    }

    private void setDiceImage() {
        if (diceImage == null) return;
        try {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/dice.jpg");
            if (s == null) s = getClass().getResourceAsStream("/game/gui/views/6.png");
            if (s != null) diceImage.setImage(new Image(s));
        } catch (Exception e) { System.err.println(e.getMessage()); }
    }

    private void updateDiceImage(int value) {
        if (diceImage == null) return;
        try {
            java.io.InputStream s = getClass().getResourceAsStream("/game/gui/views/" + value + ".png");
            if (s == null) s = getClass().getResourceAsStream("/game/gui/views/dice" + value + ".jpg");
            if (s != null) diceImage.setImage(new Image(s));
        } catch (Exception e) { System.err.println(e.getMessage()); }
    }

    private void addDiceClickEffect() {
        if (diceImage == null) return;
        diceImage.setStyle("-fx-effect:dropshadow(gaussian,gold,20,0.8,0,0);");
        new Timeline(new KeyFrame(Duration.millis(200), e -> diceImage.setStyle(""))).play();
    }
}