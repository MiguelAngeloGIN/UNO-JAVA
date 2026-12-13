package controllers;

import enums.Position;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import models.Card;
import models.Player;
import models.Game;
import views.PlayerView;

import java.util.ArrayList;


public class GameController {

    @FXML private ImageView uno;
    @FXML private AnchorPane root;
    @FXML private HBox topContainer;
    @FXML private HBox bottomContainer;
    @FXML private VBox leftContainer;
    @FXML private VBox rightContainer;
    @FXML private ImageView discarded;
    @FXML private ImageView drawPile;

    private String gameMode;
    private PlayerView curPlayerView;
    private Game game;

    private final ArrayList<PlayerView> playerViews = new ArrayList<>();


    public void receivePlayers(ArrayList<Player> players, String gameMode) {
        this.gameMode = gameMode;
        this.game = new Game(players, gameMode);
        game.distributeCards();
        java.util.ArrayList <Player> sequence = game.getSequence();
        displayCardsInContainer(sequence);
        curPlayerView.toggleCards();
        playPlayableCards();
    }

    public void manageTurns(){
        int direction = game.getDirection();
        int turn = playerViews.indexOf(curPlayerView);
        curPlayerView.toggleCards();
        turn = (turn + direction + playerViews.size())%playerViews.size();
        curPlayerView =  playerViews.get(turn);
        curPlayerView.toggleCards();
        playPlayableCards();
    }


    public void displayCardsInContainer(ArrayList<Player> sequence) {

        for (int i = 0; i<sequence.size(); i++) {
            Player player = sequence.get(i);
            switch (i % 4) {
                case 0 -> addPlayerView(player, Position.BOTTOM, bottomContainer);
                case 1 -> addPlayerView(player, Position.TOP, topContainer);
                case 2 -> addPlayerView(player, Position.RIGHT, rightContainer);
                case 3 -> addPlayerView(player, Position.LEFT, leftContainer);
            }
        }
    }


    public void addPlayerView(Player player, Position position, Pane container) {

        PlayerView playerView = new PlayerView(player, position);
        playerViews.add(playerView);

        if (curPlayerView == null) {
            curPlayerView = playerView;
        }
        container.getChildren().add(playerView.getPlayerArea());
    }


    public void playPlayableCards() {
        Player player = curPlayerView.getPlayer();

        player.calculatePlayableCards(game.getTopCard(), game.getCurColor());

        HBox hand = organizeHand(player);
        ArrayList<Card> playableCards = player.getPlayableCards();

        enablePlayableCards(player, hand, playableCards);
    }

    public void drawCards() {
        Player player = curPlayerView.getPlayer();
        HBox hand = curPlayerView.getHand();
        Card card = game.drawCard(player);
        curPlayerView.initializeCards(hand, card);
        playPlayableCards();
    }

    private void enablePlayableCards(Player player, HBox hand, ArrayList<Card> playableCards){

        for (Node node : hand.getChildren()) {
            ImageView cardView = (ImageView) node;
            Card card = (Card) cardView.getUserData();

            if (playableCards.contains(card)) {
                cardView.setEffect(null);
                cardView.setOnMouseClicked(event -> {
                    if (event.getClickCount()==2){
                        game.playCard(card, player);
                        hand.getChildren().remove(cardView);
                        discarded.setImage(cardView.getImage());

                        playPlayableCards();
                    }
                });
            }
            else {
                cardView.setEffect(curPlayerView.getGrayEffect());
                cardView.setOnMouseClicked(null);
            }
        }
    }

    private HBox organizeHand(Player player){

        HBox hand = curPlayerView.getHand();
        ArrayList<ImageView> handCopy = new ArrayList<>();

        for (Node node : hand.getChildren()) {
            handCopy.add((ImageView) node);
        }
        ArrayList<Card> playableCards = new ArrayList<>(player.getPlayableCards());
        ArrayList<Card> nonPlayableCards = new ArrayList<>(player.getCards());
        nonPlayableCards.removeAll(playableCards);
        hand.getChildren().clear();

        reAddCardToHand(hand, handCopy, playableCards);
        reAddCardToHand(hand, handCopy, nonPlayableCards);

        return  hand;
    }

    private void reAddCardToHand(HBox hand, ArrayList<ImageView> handCopy, ArrayList<Card> cardsList){
        for  (Card card : cardsList) {
            for (ImageView copy : handCopy) {
                if(copy.getUserData() == card){
                    hand.getChildren().add(copy);
                }
            }
        }
    }


}
