package models;

import enums.Color;
import enums.Effect;

import java.util.ArrayList;

public class Player {
    private final String name;
    private final String avatar;
    private final ArrayList<Card> cards = new ArrayList<Card>();
    private final ArrayList<Card> playableCards = new ArrayList<Card>();

    public Player(String name,  String avatar) {
        this.name = name;
        this.avatar = avatar;
    }

    public String getUsername() {
        return name;
    }
    public String getAvatar() {return avatar;}
    public ArrayList<Card> getCards(){
        return new ArrayList<>(cards);
    }
    public ArrayList<Card> getPlayableCards(){
        return new ArrayList<>(this.playableCards);
    }

    public void clearCards(){
        cards.clear();
    }
    public boolean hasCards(){
        return !cards.isEmpty();
    }


    public void calculatePlayableCards(Card top, Color curColor) {
        playableCards.clear();
        for(Card card : this.cards){
            if(top == null){
                playableCards.add(card);
            }
            else if (card.canPlay(top)) {
                playableCards.add(card);
            }

            else if (top.getValue().equalsIgnoreCase("WildCard") || top.getValue().equalsIgnoreCase("Draw4")) {
                if(card.canPlayOnColor(curColor)){
                    playableCards.add(card);
                }
            }
        }
    }

    public void recalculatePlayableCards(Card top) {
        playableCards.clear();
        for(Card card : this.cards){
            if(card.canPlayAgain(top)){
                playableCards.add(card);
            }
        }
    }

    public void calculatePlayableCardsOnDraw(Card top, Color curColor) {
        playableCards.clear();

        for (Card card : cards) {
            if (top.getValue().equalsIgnoreCase("Draw4")) {
                if (card.getEffect() == Effect.DRAW4 ||
                        card.canPlayOnColor(curColor) && card.canPlayOnDraw(top)) {
                    playableCards.add(card);
                }
            } else if (card.canPlayOnDraw(top)) {
                playableCards.add(card);
            }
        }
    }

    public void removeCard(Card card){
        this.cards.remove(card);
    }

    public void addCard(Card card){
        this.cards.add(card);
    }
}

