package controllers;

import enums.Position;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.Cursor;
import javafx.scene.effect.Glow;
import javafx.scene.media.AudioClip;

import javafx.util.Duration;
import models.Card;
import models.Player;
import models.Game;
import views.PlayerView;


import java.util.ArrayList;
import java.util.Objects;


public class GameController {

    @FXML private ImageView uno;
    @FXML private ImageView gameOver;
    @FXML private HBox topContainer;
    @FXML private HBox bottomContainer;
    @FXML private VBox leftContainer;
    @FXML private VBox rightContainer;
    @FXML private ImageView discarded;
    @FXML private ImageView drawPile;
    @FXML private Button passTurn;

    private PlayerView curPlayerView;
    private Game game;
    private boolean hasDrawn = false;
    private boolean hasPlayedDrawnCard = false;
    private Card drawnCard;
    private final AudioClip unoSound = new AudioClip(
            Objects.requireNonNull(getClass().getResource("/audio/uno.mp3")).toExternalForm()
    );

    private final AudioClip gameOverSound = new AudioClip(
            Objects.requireNonNull(getClass().getResource("/audio/gameOver.mp3")).toExternalForm()
    );

    private final ArrayList<PlayerView> playerViews = new ArrayList<>();


    public void receivePlayers(ArrayList<Player> players, String gameMode) {
        this.game = new Game(players, gameMode);
        game.startGame();
        java.util.ArrayList <Player> sequence = game.getSequence();
        displayCardsInContainer(sequence);
        curPlayerView.toggleCards();
        playPlayableCards();
    }

    @FXML
    private void initialize() {
        drawPile.setCursor(Cursor.HAND);
        drawPile.setOnMouseClicked(event -> drawCards());
        passTurn.setOnAction(event -> {nextTurn(1);});
    }


    public void nextTurn(int multiplier){
        if (game.isGameOver()) {
            return;
        }
        hasDrawn = false;
        hasPlayedDrawnCard = false;
        drawnCard = null;
        passTurn.setVisible(false);
        curPlayerView.toggleCards();
        game.nextTurn(multiplier);
        Player curPlayer = game.getCurrentPlayer();
        curPlayerView =  getPlayerViewFromPlayer(curPlayer);
        if (curPlayerView == null) {
            throw new IllegalStateException("PlayerView not found");
        }
        curPlayerView.toggleCards();
        playPlayableCards();
    }



    private PlayerView getPlayerViewFromPlayer(Player player){
        for(PlayerView playerView : playerViews){
            if(playerView.getPlayer() == player){
                return playerView;
            }
        }
        return null;
    }

    private Pane getContainerFromPlayerView(PlayerView playerView){
        if(leftContainer.getChildren().contains(playerView.getPlayerArea())){
            return leftContainer;
        }
        else if(rightContainer.getChildren().contains(playerView.getPlayerArea())){
            return rightContainer;
        }
        else if(topContainer.getChildren().contains(playerView.getPlayerArea())){
            return topContainer;
        }
        else if(bottomContainer.getChildren().contains(playerView.getPlayerArea())){
            return bottomContainer;
        }
        else{
            return null;
        }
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

    public void playCardsAgain(){
        Player player = curPlayerView.getPlayer();
        player.recalculatePlayableCards(game.getTopCard(), game.getCurColor());
        HBox hand = organizeHand(player);
        ArrayList<Card> playableCards = player.getPlayableCards();

        manageCardsState(player, hand, playableCards);
    }


    public void playPlayableCards() {
        Player player = curPlayerView.getPlayer();

        player.calculatePlayableCards(game.getTopCard(), game.getCurColor());

        HBox hand = organizeHand(player);
        ArrayList<Card> playableCards = player.getPlayableCards();

        manageCardsState(player, hand, playableCards);
    }

    public void drawCards() {
        if (game.isGameOver()) {
            return;
        }
        if (hasDrawn || hasPlayedDrawnCard) {
            return;
        }

        Player player = curPlayerView.getPlayer();
        HBox hand = curPlayerView.getHand();
        Card card = game.drawCard(player);
        hasDrawn = true;

        for (Node node : hand.getChildren()) {
            ImageView cardView = (ImageView) node;
            disableCard(cardView);
        }
        ImageView newView =  curPlayerView.initializeCards(hand, card);
        Card newCard = (Card) newView.getUserData();
        drawnCard = newCard;

        hand.getChildren().remove(newView);
        hand.getChildren().addFirst(newView);

        player.calculatePlayableCards(game.getTopCard(), game.getCurColor());

        if (player.getPlayableCards().contains(newCard)) {
            enablePlayableCard(player, hand, newView, newCard);
            passTurn.setVisible(true);

        } else {
            PauseTransition pauseTransition = new PauseTransition(Duration.seconds(1));
            pauseTransition.setOnFinished(event -> {nextTurn(1);});
            pauseTransition.play();
        }
    }


    private void manageCardsState(Player player, HBox hand, ArrayList<Card> playableCards){

        for (Node node : hand.getChildren()) {
            ImageView cardView = (ImageView) node;
            Card card = (Card) cardView.getUserData();

            if (playableCards.contains(card)) {
                enablePlayableCard(player, hand, cardView, card);
            }
            else {
                disableCard(cardView);
            }
        }
    }

    private void enablePlayableCard(Player player, HBox hand, ImageView cardView, Card card){
        cardView.setEffect(null);
        cardView.setCursor(Cursor.HAND);

        cardView.setOnMouseEntered(event ->
                cardView.setEffect(new Glow(0.5))
        );

        cardView.setOnMouseExited(event ->
                cardView.setEffect(null)
        );
        cardView.setOnMouseClicked(event -> {
            if (game.isGameOver()) {
                return;
            }
            if (event.getClickCount()==2){
                game.playCard(card, player);
                hand.getChildren().remove(cardView);
                discarded.setImage(cardView.getImage());

                if (game.checkUno()){
                    if (game.getGameMode().equals("Normal") || playerViews.size() == 2) {

                    }
                    else {
                        removePlayerView(player);
                        updateCurrentPlayerView();
                    }

                    passTurn.setVisible(false);
                    uno.setVisible(true);
                    unoSound.play();

                    PauseTransition pause = new PauseTransition(Duration.seconds(1.5));

                    pause.setOnFinished(event2 -> {
                        uno.setVisible(false);

                        if (game.isGameOver()) {
                            gameOver.setVisible(true);
                            gameOverSound.play();
                        }
                    });

                    pause.play();
                }

                else {
                    if (card == drawnCard) {
                        hasPlayedDrawnCard = true;

                    }
                    passTurn.setVisible(true);

                    playCardsAgain();

                    if (player.getPlayableCards().isEmpty()) {
                        nextTurn(1);
                    }
                }
            }
        });
    }

    private void removePlayerView(Player player) {
        PlayerView playerview = getPlayerViewFromPlayer(player);
        Pane container = getContainerFromPlayerView(playerview);
        container.getChildren().remove(playerview.getPlayerArea());
        playerViews.remove(playerview);
    }

    private void updateCurrentPlayerView() {
        hasDrawn =  false;
        hasPlayedDrawnCard =  false;
        drawnCard = null;
        passTurn.setVisible(false);
        curPlayerView = getPlayerViewFromPlayer(game.getCurrentPlayer());

        if (curPlayerView == null) {
            throw new IllegalStateException("PlayerView not found");
        }

        curPlayerView.toggleCards();
        playPlayableCards();
    }


    private void disableCard(ImageView cardView){
        cardView.setEffect(curPlayerView.getGrayEffect());
        cardView.setOnMouseClicked(null);
        cardView.setCursor(Cursor.DEFAULT);
        cardView.setOnMouseEntered(null);
        cardView.setOnMouseExited(null);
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
