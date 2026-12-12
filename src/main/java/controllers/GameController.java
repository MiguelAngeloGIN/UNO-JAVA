package controllers;

import enums.Position;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import models.Card;
import models.Player;
import models.Game;
import views.PlayerView;

import java.util.ArrayList;
import java.util.Objects;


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

    }

    public void manageTurns(){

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

    public void toggleCards(){
        curPlayerView.toggleCards();
    }

    public void playPlayableCards(){
        Player player = curPlayerView.getPlayer();
        HBox hand = curPlayerView.getHand();
        if (player.getPlayableCards() != null){
            ArrayList<Card> playableCards = new ArrayList<>(player.getPlayableCards());

            for (Node node : hand.getChildren()) {
                ImageView cardView = (ImageView) node;

                for (Card card : playableCards) {
                    String path = Objects.requireNonNull(getClass().getResource(card.getImagePath())).toExternalForm();

                    if (cardView.getImage().getUrl().equals(path)) {
                        cardView.setEffect(null);
                        cardView.setOnMouseClicked(event -> {
                            if (event.getClickCount()==2){
                                game.playCard(card, player);
                                hand.getChildren().remove(cardView);
                                discarded.setImage(cardView.getImage());
                            }
                        });

                    }
                }
            }
        }
    }





//    public void setDiscarded(Game game) {
//        String path = game.getTopCard().getImagePath();
//        Image image = new Image(path);
//        discarded.setImage(image);
//
//    }
}
