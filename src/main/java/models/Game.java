package models;


import java.util.ArrayList;

import enums.Color;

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
            nextTurn();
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


    public void playCard(Card card, Player player){
        player.removeCard(card);
        deck.pushCard(card);
        topCard = card;
        curColor = card.getColor();
    }

    public Card drawCard(Player player){
        Card card = deck.takeCard();
        player.addCard(card);
        return card;
    }



    public void turnEffect(Card card){
        switch (card.getEffect()) {
            case SKIP -> {
                nextTurn(2);
            }
            case REVERSE -> {
                direction *= -1;
                nextTurn(1);
            }
            case ZERO -> {
                ArrayList<ArrayList<Card>> temp = new ArrayList<>();

                for (Player player : sequence) {
                    temp.add(player.getCards());
                    player.clearCards();
                }

                for (int i = temp.size()-1; i >= 0 ; i--) {
                    Player player = sequence.get(i);
                    for (Card c : temp.get((i-1 + temp.size())%temp.size())) {
                        player.addCard(c);
                    }
                }
                nextTurn(1);
            }

        }
    }

    public void colorEffect(Color chosenColor){
        curColor = chosenColor;
    }


    public void onDrawEffect(Card card){
        switch(card.getEffect()){
            case SKIP -> {
                hasToDraw = 0;
            }
            case REVERSE -> {

            }
            case DRAW2 -> {
                hasToDraw += 2;
            }
            case DRAW4 -> {
                hasToDraw += 4;
            }
        }
    }


    public void nextTurn(int multiplier){
        if (currentPlayer == null)  {
            currentPlayer = sequence.get(0);
            curPlayerPosition = 0;


        }
        else{
            int next = curPlayerPosition + direction * multiplier;
            curPlayerPosition = (next + sequence.size()) % sequence.size();
            currentPlayer = sequence.get(curPlayerPosition);

        }
    }

    public void nextTurn() { // for when a player is removed (uno)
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

