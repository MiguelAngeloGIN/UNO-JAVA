package models;

import enums.Color;
import enums.Effect;

import java.util.Locale;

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

    public String getImagePath(){
        return "/images/cards/" +color.toString().toLowerCase(Locale.ROOT) + "/" + value.toLowerCase(Locale.ROOT) + ".png";
    }

    public boolean canPlayOnColor(Color chosenColor) {
        return chosenColor.equals(color);
    }

    public boolean canPlayAgain(Card top){
        return top.value.equals(value);
    }

    public boolean canPlayOnDraw(Card top) {
        return effect != Effect.ZERO &&
                effect != Effect.NONE &&
                effect != Effect.WILDCARD &&
                canPlay(top);
    }

    public String message() {
        return "";
    }


}
