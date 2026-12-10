package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import models.Player;

import java.io.IOException;
import java.util.ArrayList;


public class PlayerSetupController {

    @FXML
    private Label modeLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private HBox avatars1;

    @FXML
    private HBox avatars2;


    @FXML
    private VBox selectedBox;

    @FXML
    private TextField username;

    private String avatar;

    private String gameMode;

    private Integer totalPlayers;

    private ImageView curAvatarImage;

    private final ColorAdjust grayEffect = new ColorAdjust();

    private final ArrayList<Player> selectedPlayers =  new ArrayList<>();

    public PlayerSetupController(){
        grayEffect.setSaturation(-1);
    }


    public void receiveMain(String gameMode, Integer totalPlayers){
        this.gameMode = gameMode;
        this.totalPlayers = totalPlayers;
        totalLabel.setText("Total: " + totalPlayers.toString());
        modeLabel.setText("Game mode: " + gameMode);
        grayHBox(avatars1);
        grayHBox(avatars2);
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

        else if (username.length() < 3 || username.length() > 8) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid username length");
            alert.setContentText("Username must be between 3 and 8 characters.");
            alert.showAndWait();
        }

        else{
            Player selectedPlayer = new Player(username, avatar);
            this.selectedPlayers.add(selectedPlayer);
            Image image =  new Image(avatar);
            ImageView imageView = new ImageView(image);
            displaySelectedPlayer(username, imageView);
            this.username.clear();
            this.avatar = null;
            if (curAvatarImage != null){
                curAvatarImage.setEffect(grayEffect);
                curAvatarImage = null;
            }

        }
    }

    public void displaySelectedPlayer(String username, ImageView avatar){
        HBox selected = new HBox();
        Label usernameLabel = new Label(username);
        selectedBox.getChildren().add(selected);
        avatar.setFitHeight(72);
        avatar.setFitWidth(80);
        usernameLabel.setStyle("-fx-font-size: 24;");
        selected.setAlignment(Pos.BOTTOM_LEFT);
        selected.setSpacing(10);
        selected.getChildren().add(avatar);
        selected.getChildren().add(usernameLabel);
    }

    public void selectAvatar(ActionEvent event){
        if(event.getSource() instanceof Button button){
            this.avatar = getAvatarPath(button);
            if(button.getGraphic() instanceof ImageView imageView){
                if (curAvatarImage != null){
                    curAvatarImage.setEffect(grayEffect);
                }
                imageView.setEffect(null);
                this.curAvatarImage = imageView;
            }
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

    public void grayHBox(HBox hBox){
        for(Node node :hBox.getChildren()){
            if(node instanceof Button button){
                if(button.getGraphic() instanceof ImageView imageView){
                    imageView.setEffect(grayEffect);
                }
            }
        }
    }

    public void go() throws IOException {
        if (this.selectedPlayers.size() == this.totalPlayers) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/game.fxml"));
            Parent root = loader.load();

            GameController gameController = loader.getController();
            gameController.receivePlayers(selectedPlayers, gameMode);
            selectedBox.getScene().setRoot(root);
        }
        else  {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error");
            alert.setHeaderText("Player count not reached");
            alert.setContentText("Please select " +  this.totalPlayers + " players" );
            alert.showAndWait();
        }

    }


}
