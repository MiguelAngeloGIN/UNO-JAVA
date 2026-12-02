package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;


public class MainMenuController implements Initializable {

    @FXML
    private Label totalLabel;

    @FXML
    private Label modeLabel;

    @FXML
    private ChoiceBox<String> gameMode;

    private final String[] modes = {"Normal", "Knockout Tournament"};

    @FXML
    private ComboBox<Integer> totalPlayers;

    private final Integer[] totals = {2, 3, 4, 5, 6, 7, 8, 9, 10 };

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        gameMode.getItems().addAll(modes);
        totalPlayers.getItems().addAll(totals);

    }

    public void go(TextField total, TextField Type){
        Integer totalPlayers = Integer.parseInt(total.getText());
    }


}




