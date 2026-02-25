package dev.chuckkoch.blackjack.domain.model;

import dev.chuckkoch.blackjack.domain.enums.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Deck {
    private List<Card> deckInPlay;
    private Suit suit;
    private Value value;
    private int numCards;

    public Deck() {
        Suit[] suits = Suit.values();
        Value[] values = Value.values();

        deckInPlay = new ArrayList<>();

        for (int i = 0; i < suits.length; i++) {
            suit = suits[i];
            for(int j = 0; j < values.length; j++) {
                value = values[j];
                deckInPlay.add(new Card(suit, value));
            }
        }
    }

    public List<Card> getDeck() {
        return deckInPlay;
    }
}
