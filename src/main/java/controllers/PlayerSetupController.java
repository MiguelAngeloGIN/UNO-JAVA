package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import models.Player;

import java.util.ArrayList;


public class PlayerSetupController {

    @FXML
    private Label modeLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private VBox selectedBox;

    @FXML
    private TextField username;

    private String avatar;

    private String gameMode;

    private Integer totalPlayers;

    private final ArrayList<Player> selectedPlayers =  new ArrayList<>();


    public void receiveMain(String gameMode, Integer totalPlayers){
        this.gameMode = gameMode;
        this.totalPlayers = totalPlayers;
        totalLabel.setText(totalPlayers.toString());
        modeLabel.setText(gameMode);
    }

    public void addSelectedPlayer(){
        String username = this.username.getText();
        String avatar = this.avatar;
        if(username.isBlank() || avatar == null){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Username or Avatar not selected");
            alert.setContentText("Please enter username and choose an avatar");
            alert.showAndWait();

        }
        else if(selectedPlayers.stream().anyMatch(player ->(player.getUsername().equalsIgnoreCase(username)))){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Duplicate username");
            alert.setContentText("Username already exists. Choose another username.");
            alert.showAndWait();
        }

        else if(selectedPlayers.size()==totalPlayers){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Player limit reached");
            alert.setContentText("You can only choose " + totalPlayers + " players.");
            alert.showAndWait();
        }

        else{
            Player selectedPlayer = new Player(username, avatar);
            this.selectedPlayers.add(selectedPlayer);
        }
    }

    public void displaySelectedPlayer(String username, ImageView avatar){
        HBox selected = new HBox();
        Label usernameLabel = new Label(username);
        selectedBox.getChildren().add(selected);
        avatar.setFitHeight(22);
        avatar.setFitWidth(15);
        selected.setSpacing(10);
        selected.getChildren().add(avatar);
        selected.getChildren().add(usernameLabel);
    }

    public void selectAvatar(ActionEvent event){
        if(event.getSource() instanceof Button button){
            this.avatar = getAvatarPath(button);
        }
    }

    public String getAvatarPath(Button button) {
        if (button.getGraphic() instanceof ImageView imageView) {
            if (imageView.getImage() != null) {
                return imageView.getImage().getUrl();
                }
            }
        return null;
    }
}
