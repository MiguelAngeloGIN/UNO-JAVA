package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.*;

import java.io.IOException;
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

    public void submit() throws IOException {

        String mode = gameMode.getSelectionModel().getSelectedItem();
        Integer total = totalPlayers.getValue();

        if (mode != null && total != null) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/playerSetup.fxml"));
            Parent root = loader.load();

            PlayerSetupController playerSetupController = loader.getController();
            playerSetupController.receiveMain(mode, total);
            totalPlayers.getScene().setRoot(root);
        }

        else  {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Mode or Total Players not selected");
            alert.setContentText("Please select a Mode and the Total Players number");
            alert.showAndWait();
        }


    }


}




