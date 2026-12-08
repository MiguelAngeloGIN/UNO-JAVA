package models;


import java.util.ArrayList;
import java.util.Stack;
import utils.EffectHandler;

public class Game {
    ArrayList<Player> sequence = new ArrayList<Player>();
    Stack<Card> drawDeck = new Stack<Card>();
    Stack<Card> discardDeck = new Stack<Card>();
    private final String gameMode;
    private Boolean gameOver = true;

    Deck deck = new Deck();

    public Game(ArrayList<Player> sequence,  String gameMode ) {
        this.sequence = sequence;
        this.gameMode = gameMode;
    }

    public ArrayList<Player> getSequence() {
        return sequence;
    }

    public void startGame(){
        gameOver = false;
    }

    public void gameLoop(Card top){
        while (!gameOver){
            for(Player player : sequence){
                int cur = sequence.indexOf(player);
                if (!player.hasPlayableCards(top).isEmpty()){


                }
            }
        }

    }

    public void playCard(Card card, Player player){
        player.removeCard(card);
        discardDeck.push(card);
    }

    public void drawCard(Player player){
        Card card = drawDeck.pop();
        player.addCard(card);
    }










}

