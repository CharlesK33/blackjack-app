package dev.chuckkoch.blackjack.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Shoe {
    private int cutCardPos;
    private Stack<Card> shoe;
    Deck deck;

    public Shoe(int numberOfDecks) {
        shoe = new Stack<>();
        deck = new Deck();
        List<Card> cards = new ArrayList<>(deck.getDeck());

        for(int i = 0; i < numberOfDecks; i++) {
            for(int j = 0; j < cards.size(); j++) {
                shoe.push(cards.get(j));
            }
        }

    }

    public Stack<Card> getShoe() {
        return shoe;
    }

    public int calcCutCardPos() {
        //Calculates a position for cut card 40-60% through the shoe
        return cutCardPos;
    }

    public int getCutCardPos() {
        return cutCardPos;
    }

    public Card dealCard() {
        return shoe.pop();
    }
}
