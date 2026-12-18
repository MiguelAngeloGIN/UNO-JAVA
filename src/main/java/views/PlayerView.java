package views;

import enums.Position;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;

import models.Card;
import models.Player;

import java.util.ArrayList;



public class PlayerView {
    private final Player player;
    private final HBox playerArea;
    private final StackPane cardsPane;
    private final StackPane infoPane;
    private final VBox playerInfo;
    private final HBox hand;
    private final HBox backCards;
    private final Position position;
    private final StackPane wrapper;
    private final ScrollPane handScroll;
    private final ColorAdjust grayEffect = new ColorAdjust();

    public PlayerView(Player player, Position position) {

        this.player = player;
        this.hand = getPlayerHand(player);
        this.position = position;
        this.backCards = addBackCards();
        this.handScroll = setScrolling();

        Label username = new Label(player.getUsername());
        username.setStyle("-fx-font-size: 24;");

        Image img = new Image (player.getAvatar());
        ImageView avatar = new ImageView(img);
        avatar.setFitHeight(90);
        avatar.setFitWidth(98);

        backCards.setVisible(true);
        backCards.setManaged(true);
        handScroll.setVisible(false);
        handScroll.setManaged(false);

        playerArea = new HBox();
        playerInfo = new VBox(avatar, username);
        cardsPane = new StackPane(backCards, handScroll);
        infoPane = new StackPane(playerInfo);

        playerArea.setSpacing(20);
        playerArea.getChildren().addAll(infoPane, cardsPane);

        wrapper = new StackPane(playerArea);

        organizePlayerArena();

        grayEffect.setSaturation(-0.3);
    }

    public  Player getPlayer(){
        return player;
    }
    public HBox getHand() {
        return hand;
    }
    public HBox getBackCards() {
        return backCards;
    }
    public StackPane getPlayerArea() {return wrapper;}
    public ColorAdjust getGrayEffect() {return grayEffect;}



    private HBox addBackCards() {

        HBox backCards = new HBox();
        backCards.setSpacing(-130);

        for (int i = 0; i < 7; i++) {
            Image c = new Image("/images/cards/back2.png");
            ImageView backCard = new ImageView(c);
            backCard.setFitWidth(145);
            backCard.setFitHeight(190);

            backCards.getChildren().add(backCard);
        }
        return  backCards;
    }

    private HBox getPlayerHand(Player player) {
        HBox hand = new HBox();
        ArrayList<Card> cards = player.getCards();
        for (Card card : cards) {
            initializeCards(hand, card);
        }
        return hand;
        }


    public ImageView initializeCards(HBox hand, Card card) {
        Image img = new Image(card.getImagePath());
        ImageView cardView = new ImageView(img);
        cardView.setUserData(card);
        cardView.setFitWidth(145);
        cardView.setFitHeight(190);
        cardView.setEffect(grayEffect);
        hand.getChildren().add(cardView);
        return  cardView;
    }

    private ScrollPane setScrolling(){
        ScrollPane scrollPane = new ScrollPane(hand);

        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setPrefViewportWidth(900);
        scrollPane.setPrefViewportHeight(190);

        scrollPane.setMaxWidth(900);
        scrollPane.setMaxHeight(200);

        scrollPane.setFitToWidth(false);
        scrollPane.setPannable(true);

        return scrollPane;
    }

    private void organizePlayerArena() {

        playerInfo.setAlignment(Pos.BOTTOM_CENTER);

        boolean vertical = position == Position.LEFT
                || position == Position.RIGHT;

        playerArea.applyCss();

        double width = playerArea.prefWidth(-1);
        double height = playerArea.prefHeight(-1);

        playerArea.setMinSize(width, height);
        playerArea.setPrefSize(width, height);
        playerArea.setMaxSize(width, height);

        if (vertical) {
            wrapper.setMinSize(height, width);
            wrapper.setPrefSize(height, width);
            wrapper.setMaxSize(height, width);
        } else {
            wrapper.setMinSize(width, height);
            wrapper.setPrefSize(width, height);
            wrapper.setMaxSize(width, height);
        }

        switch (position) {
            case LEFT -> playerArea.setRotate(90);
            case RIGHT -> playerArea.setRotate(270);
            case TOP -> playerArea.setRotate(180);
            case BOTTOM -> playerArea.setRotate(0);
        }
    }

    public void refreshHand() {
        hand.getChildren().clear();

        for (Card card : player.getCards()) {
            initializeCards(hand, card);
        }
    }


    public void toggleCards(){
        if(backCards.isVisible()){
            backCards.setVisible(false);
            backCards.setManaged(false);
            handScroll.setVisible(true);
            handScroll.setManaged(true);
        }
        else{
            handScroll.setVisible(false);
            handScroll.setManaged(false);
            backCards.setVisible(true);
            backCards.setManaged(true);
        }
    }
}
