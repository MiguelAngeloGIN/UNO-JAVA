package utils;

import models.Card;
import models.Player;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class EffectHandler {

    public int drawEffect(int total, Player player,
                           Stack<Card> drawDeck, int cur) {
        for (int i = 0; i < total; i++) {
            Card drawnCard = drawDeck.pop();
            player.addCard(drawnCard);
        }
        return cur;
    }

    public int revertEffect(int cur) {
        return cur-1;
    }


}
