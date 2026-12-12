package controllers;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import models.Player;
import models.Game;
import views.PlayerView;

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
        //displayCardsInContainer(sequence);
        curPlayer = sequence.get(0);
    }


//    public void displayCardsInContainer(ArrayList<Player> sequence) {
//
//        for (int i = 0; i<sequence.size(); i++) {
//            switch (i % 4) {
//                case 0 -> addBackCards(0, bottomContainer);
//                case 1 -> addBackCards(180, topContainer);
//                case 2 -> addBackCards(270, rightContainer);
//                case 3 -> addBackCards(90, leftContainer);
//            }
//
//        }
//    }


    public void addBackCards(Player player, Pane container, Pane hand, int rotation) {

        Pane backCards = (container instanceof HBox) ? new HBox() : new VBox();



        for (int i = 0; i < 7; i++) {
            Image c = new Image("/images/cards/back2.png");
            ImageView backCard = new ImageView(c);
            backCard.setFitWidth(145);
            backCard.setFitHeight(174);
            backCard.setRotate(rotation);

            if (backCards instanceof HBox hbox) {
                hbox.getChildren().add(backCard);
                hbox.setSpacing(-130);
            }
            else {
                VBox vbox = (VBox) backCards;

                StackPane wrapper = new StackPane(backCard);
                wrapper.setMinSize(174, 145);
                wrapper.setPrefSize(174, 145);
                wrapper.setMaxSize(174, 145);

                vbox.getChildren().add(wrapper);
                vbox.setSpacing(-130);
            }
        }
        PlayerView playerView = new PlayerView(player, playerArea, hand, backCards);

        container.getChildren().add(backCards);
    }


    public void displayPlayerCard(Player player){
    }

    public void setDiscarded(Game game) {
        String path = game.getTopCard().getImagePath();
        Image image = new Image(path);
        discarded.setImage(image);

    }
}
