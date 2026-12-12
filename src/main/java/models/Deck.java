package models;

import cards.*;
import enums.Color;
import java.util.Stack;
import java.util.Collections;

public class Deck {
    private final Stack<Card> drawDeck = new Stack<Card>();
    private final Stack<Card> discardDeck = new Stack<Card>();

    public Deck() {
        createCards();
        Collections.shuffle(drawDeck);
    }

    public void createCards() {
        createRegularCards();
        createRegularCards();
        createColorlessCards();
        createColoredCards();
        createColoredCards();
    }

    public Stack<Card> getDrawDeck() {
        return drawDeck;
    }
    public Stack<Card> getDiscardDeck() {
        return discardDeck;
    }

    public void createRegularCards() {
        for (int i = 1; i < 10; i++) {
            for (Color color : Color.values()) {
                if (color == Color.NONE) continue;
                Card card = new Regular(color, String.valueOf(i));
                drawDeck.push(card);
            }
        }
    }

    public void createColorlessCards() {
        for (int i = 0; i < 4; i++) {
            Card wildcard = new WildCard();
            drawDeck.push(wildcard);
            Card draw4 = new Draw4();
            drawDeck.push(draw4);
        }
    }

    public void createColoredCards() {
        for (Color color : Color.values()) {
            if (color == Color.NONE) continue;
            Card zero = new Zero(color);
            drawDeck.push(zero);
            Card reverse = new Reverse(color);
            drawDeck.push(reverse);
            Card skip = new Skip(color);
            drawDeck.push(skip);
            Card draw2 = new Draw2(color);
            drawDeck.push(draw2);
        }
    }

    public Card takeCard() {
        if (drawDeck.size() == 1) {
            refillDrawDeck();
        }
       return drawDeck.pop();
    }

    public void pushCard(Card card) {
        discardDeck.push(card);
    }

    public void refillDrawDeck() {
        Card top = discardDeck.pop();
        Collections.shuffle(discardDeck);

        while (!discardDeck.isEmpty()) {
            Card card =  discardDeck.pop();
            drawDeck.push(card);
        }
        discardDeck.push(top);
    }
}
