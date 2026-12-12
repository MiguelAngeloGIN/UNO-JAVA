package views;

import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import models.Player;


public class PlayerView {
    private final Player player;
    private final Pane playerArea;
    private final StackPane cardsPane;
    private final Pane playerInfo;
    private final Pane hand;
    private final Pane backCards;

    public PlayerView(Player player, Pane hand, Pane backCards, boolean horizontal) {

        this.player = player;
        this.hand = hand;
        this.backCards = backCards;

        Label username = new Label(player.getUsername());

        Image img = new Image (player.getAvatar());
        ImageView avatar = new ImageView(img);

        backCards.setVisible(true);
        backCards.setManaged(true);
        hand.setVisible(false);
        hand.setManaged(false);

        playerArea = horizontal ? new VBox() : new HBox();
        cardsPane = new StackPane(backCards, hand);
        playerInfo = horizontal ? new HBox(username, avatar) : new VBox(username, avatar);

        playerArea.getChildren().addAll(cardsPane,  playerInfo);

        organizePlayerArena();
    }

    public  Player getPlayer(){
        return player;
    }

    public Pane getPlayerArea() {
        return playerArea;
    }
    public Pane getHand() {
        return hand;
    }
    public Pane getBackCards() {
        return backCards;
    }

    private void organizePlayerArena(){
        if (playerArea instanceof HBox){
            playerArea.setPrefHeight(220);
            playerInfo.setPrefHeight(40);
        }
        else{
            playerArea.setPrefWidth(220);
            playerInfo.setPrefWidth(40);
        }
    }

    public void toggleCards(){
        if(backCards.isVisible()){
            backCards.setVisible(false);
            backCards.setManaged(false);
            hand.setVisible(true);
            hand.setManaged(true);
        }
        else{
            hand.setVisible(false);
            hand.setManaged(false);
            backCards.setVisible(true);
            backCards.setManaged(true);
        }
    }



}
