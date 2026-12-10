package cards;

import enums.Color;
import enums.Effect;
import models.Card;

public class Draw4 extends Card {
    public Draw4() {
        super(Color.NONE, "Draw4", Effect.DRAW4);
    }

    @Override
    public boolean canPlay(Card top) {
        return true;
    }

    @Override
    public String message() {
        return "DRAW 4!!!";
    }

    @Override
    public String getImagePath(){
        return "/images/cards/wildcard/draw4.png";
    }

}
