package controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import models.Card;
import models.Player;
import models.Game;

import java.util.ArrayList;
import java.util.Arrays;

public class GameController {

    @FXML
    ImageView uno;

    @FXML
    AnchorPane root;

    @FXML
    HBox topContainer;

    @FXML
    HBox bottomContainer;

    @FXML
    VBox leftContainer;

    @FXML
    VBox rightContainer;

    @FXML
    ImageView discarded;

    String gameMode;

    Player curPlayer;

    Game game;





    public void receivePlayers(ArrayList<Player> players, String gameMode) {
        this.gameMode = gameMode;
        this.game = new Game(players, gameMode);
        java.util.ArrayList <Player> sequence = game.getSequence();
        displayCardsInContainer(sequence);
        curPlayer = sequence.get(0);
    }

    public void displayCardsInContainer(ArrayList<Player> sequence) {

        for (int i = 0; i<sequence.size(); i++) {
            switch (i % 4) {
                case 0 -> addBackCards(0, -90, 0, 0, 0, bottomContainer);
                case 1 -> addBackCards(1, 0, 0, -90, 180, topContainer);
                case 2 -> addBackCards(0, 0, -90, 0, 270, rightContainer);
                case 3 -> addBackCards(0, 0, 0, -90, 90, leftContainer);
            }

        }
    }


    public void addBackCards(int top, int right, int bottom,
                             int left, int rotation, Pane container) {
        HBox hbox = new HBox();
        for (int i = 0; i < 7; i++){
            Image c = new Image("/images/cards/back2.png");
            ImageView backCard = new ImageView(c);
            backCard.setFitWidth(145);
            backCard.setFitHeight(174);
            hbox.getChildren().add(backCard);
            HBox.setMargin(backCard, new Insets(top, right, bottom, left));
            hbox.setRotate(rotation);
        }
        if (container instanceof HBox) {
            HBox.setMargin(hbox, new Insets(0, 15, 0, 15));
        }
        else if (container instanceof VBox) {
            VBox.setMargin(hbox, new Insets(15,0 , 15, 0));
        }
        container.getChildren().add(hbox);
    }

    public void displayPlayerCard(Player player){


    }

    public void setDiscarded(Game game) {
        String path = game.getTopCard().getImagePath();
        Image image = new Image(path);
        discarded.setImage(image);

    }
}
