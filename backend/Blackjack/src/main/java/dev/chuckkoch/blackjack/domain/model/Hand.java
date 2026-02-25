package dev.chuckkoch.blackjack.domain.model;

import java.util.ArrayList;
import java.util.List;

public class Hand {
    private List<Card> hand;

    public Hand() {
        hand = new ArrayList<>();
    }

    public void dealToHand(Card card) {
        hand.add(card);
    }

    public List<Card> getHand() {
        return hand;
    }
}
