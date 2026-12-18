package models;


import java.util.ArrayList;

import enums.Color;
import enums.Effect;

public class Game {
    private ArrayList<Player> sequence = new ArrayList<Player>();
    private final String gameMode;
    private Card topCard;
    private Color curColor;
    private  Player currentPlayer;
    private int curPlayerPosition;
    private  int direction=1;
    private boolean gameOver = true;
    private int hasToDraw = 0;
    private int skipCount = 0;


    private final Deck deck = new Deck();

    public Game(ArrayList<Player> sequence,  String gameMode ) {
        this.sequence = sequence;
        this.gameMode = gameMode;
    }

    public ArrayList<Player> getSequence() {
        return sequence;
    }
    public String getGameMode() {return gameMode;}
    public Card getTopCard() {return topCard;}
    public Color getCurColor() {return curColor;}
    public Player getCurrentPlayer() {return currentPlayer;}
    public boolean isGameOver() {return gameOver;}
    public int getHasToDraw() {
        return hasToDraw;
    }



    public void startGame(){
        gameOver = false;
        currentPlayer = sequence.getFirst();
        distributeCards();
    }


    public boolean checkUno () {
        if (!currentPlayer.hasCards()) {

            if (gameMode.equals("Normal")) {
                gameOver = true;

            } else if (gameMode.equals("Knockout")) {
                if (sequence.size() == 2) {
                    gameOver = true;
                }
                sequence.remove(currentPlayer);
            }
            if (!gameOver) {
                nextTurnUno();
            }
            return true;
        }
        return false;
    }


    public void distributeCards(){
        for  (Player player : sequence) {
            for(int i = 0; i < 7; i++){
                Card card = deck.takeCard();
                player.addCard(card);
            }
        }
    }

    public ArrayList<Card> acceptDrawPenalty(Player player) {
        ArrayList<Card> drawnCards = new ArrayList<>();

        for (int i = 0; i < hasToDraw; i++) {
            drawnCards.add(drawCard(player));
        }

        hasToDraw = 0;
        return drawnCards;
    }

    public Card playCard(Card card, Player player) {
        player.removeCard(card);

        Card penaltyCard = null;

        if (!player.hasCards() && card.getEffect() != Effect.NONE) {
            penaltyCard = drawCard(player);
        }

        deck.pushCard(card);
        topCard = card;
        curColor = card.getColor();

        return penaltyCard;
    }

    public Card drawCard(Player player){
        Card card = deck.takeCard();
        player.addCard(card);
        return card;
    }

    public void applyEffect(Card card, Color chosenColor){
        switch (card.getEffect()) {
            case WILDCARD -> {
                onColorEffect(chosenColor);
            }
            case DRAW4 -> {
                onColorEffect(chosenColor);
                onDrawEffect(card);
            }
            case DRAW2 -> {
                onDrawEffect(card);
            }
            case SKIP ->  {
                onTurnEffect(card);
                onDrawEffect(card);
            }
            case ZERO, REVERSE ->  {
                onTurnEffect(card);
            }
        }
    }



    private void onTurnEffect(Card card){
        switch (card.getEffect()) {
            case SKIP -> {
                skipCount++;
            }
            case REVERSE -> {
                direction *= -1;

                if (sequence.size() == 2) {
                    skipCount++;
                }
            }

            case ZERO -> {
                ArrayList<ArrayList<Card>> temp = new ArrayList<>();

                for (Player player : sequence) {
                    temp.add(player.getCards());
                    player.clearCards();
                }

                for (int i = 0; i < sequence.size(); i++) {
                    Player player = sequence.get(i);

                    int previous = Math.floorMod(
                            i - direction, sequence.size()
                    );

                    for (Card c : temp.get(previous)) {
                        player.addCard(c);
                    }
                }
            }

        }
    }

    private void onColorEffect(Color chosenColor){
        curColor = chosenColor;
    }


    private void onDrawEffect(Card card){
        switch(card.getEffect()){
            case SKIP -> {
                hasToDraw = 0;
            }
            case DRAW2 -> {
                hasToDraw += 2;
            }
            case DRAW4 -> {
                hasToDraw += 4;
            }
        }
    }


    public void nextTurn(){
        if (currentPlayer == null)  {
            currentPlayer = sequence.getFirst();
            curPlayerPosition = 0;


        }
        else{
            int steps = 1 + skipCount;
            if (sequence.size() == 2 && skipCount > 0) {
                steps = 0;
            }
            int next = curPlayerPosition + direction * steps;
            curPlayerPosition = (next + sequence.size()) % sequence.size();
            currentPlayer = sequence.get(curPlayerPosition);
            skipCount = 0;

        }
    }

    public void nextTurnUno() { // for when a player is removed (uno)
        if (direction == 1) {
            if (curPlayerPosition > sequence.size()-1) {
                curPlayerPosition = 0;
            }
        } else if (direction == -1) {
            curPlayerPosition--;
            if (curPlayerPosition < 0) {
                curPlayerPosition = sequence.size() - 1;

            }
        }
        currentPlayer = sequence.get(curPlayerPosition);
    }

}

