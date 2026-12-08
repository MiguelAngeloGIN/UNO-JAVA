package controllers;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import models.Player;
import models.Game;

import java.util.ArrayList;

public class GameController {

    String gameMode;

    Player curPlayer;

    @FXML
    ImageView uno;



    public void receivePlayers(ArrayList<Player> players, String gameMode) {
        this.gameMode = gameMode;

        Game game = new Game(players, gameMode);
        java.util.ArrayList <Player> sequence = game.getSequence();
        curPlayer = sequence.get(0);





    }

}
