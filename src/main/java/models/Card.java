package models;

import enums.Color;
import enums.Effect;

public abstract class Card {
    private final Color color;
    private final String value;
    private final Effect effect;

    public Card(Color color,  String value, Effect effect) {
        this.color = color;
        this.value = value;
        this.effect = effect;
    }

    public Color getColor() {
        return color;
    }

    public String getValue() {
        return value;
    }

    public Effect getEffect() {
        return effect;
    }

    public abstract boolean canPlay(Card top);

    public boolean anyCanPlay(Card top){
       return top.getEffect().equals(Effect.DRAW4) || top.getEffect().equals(Effect.WILDCARD);
    }

    public String message() {
        return "";
    }


}
