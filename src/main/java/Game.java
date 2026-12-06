import models.Card;
import models.Deck;
import models.Player;

import java.util.LinkedList;
import java.util.Stack;

public class Game {
    LinkedList<Player> sequence = new LinkedList<Player>();
    Stack<Card> drawDeck = new Stack<Card>();
    Stack<Card> discardDeck = new Stack<Card>();
    private Boolean gameOver = false;


    Deck deck = new Deck();

    public void startGame(){
        gameOver = true;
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

