package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PlayerSetupController {
    @FXML
    private Label nameLabel;

    @FXML
    private Label modeLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private TextField username;

    private String gameMode;

    private Integer totalPlayers;


    public void receiveMain(String gameMode, Integer totalPlayers){
        this.gameMode = gameMode;
        this.totalPlayers = totalPlayers;
        totalLabel.setText(totalPlayers.toString());
        modeLabel.setText(gameMode);
    }
}
