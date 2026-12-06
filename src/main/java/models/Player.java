package models;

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


    public ArrayList<Card> hasPlayableCards(Card top) {
        playableCards.clear();
        for(Card card : this.cards){
            if (card.canPlay(top)){
                playableCards.add(card);
            }
        }
        return new ArrayList<>(playableCards);
    }

    public void removeCard(Card card){
        this.cards.remove(card);
    }

    public void addCard(Card card){
        this.cards.add(card);
    }
}

