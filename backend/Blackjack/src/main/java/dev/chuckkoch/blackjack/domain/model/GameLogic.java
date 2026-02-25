package dev.chuckkoch.blackjack.domain.model;

import dev.chuckkoch.blackjack.domain.enums.HandStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class GameLogic {
    private Hand playerHand;
    private Hand dealerHand;
    private Shoe shoe;
    private final int numPlayers = 2;

    public GameLogic(Hand playerHand, Hand dealerHand, Shoe shoe) {
        this.playerHand = playerHand;
        this.dealerHand = dealerHand;
        this.shoe = shoe;
    }

    public void dealInitialCards() {
        Card card;
        for (int i = 0; i < (numPlayers * 2); i++)
        {
            card = shoe.dealCard();
            if (i % 2 == 0) {
                playerHand.dealToHand(card);
            } else {
                dealerHand.dealToHand(card);
            }
        }
    }

    public void dealHitCard() {
        Card card = shoe.dealCard();
        playerHand.dealToHand(card);
    }

    public void finishDealerHand() {
        int dealerScore = scoreHand(dealerHand);

        while(dealerScore < 17) {
            Card card = shoe.dealCard();
            dealerHand.dealToHand(card);
            dealerScore = scoreHand(dealerHand);
        }
    }

    public HandStatus determineWinner() {
        int playerScore = scoreHand(playerHand);
        int dealerScore = scoreHand(dealerHand);

        if (dealerScore > playerScore && dealerScore <= 21)
        {
            return HandStatus.PLAYER_LOSE;
        } else if (dealerScore == playerScore) {
            return HandStatus.PUSH;
        } else if (playerScore > dealerScore && playerScore <= 21) {
            return HandStatus.PLAYER_WIN;
        } else if (dealerScore > 21 && playerScore <= 21) {
            return HandStatus.PLAYER_WIN;
        } else {
            return HandStatus.IN_PROGRESS;
        }


    }

    public int scoreHand(Hand hand) {
        int score = 0;
        boolean hasAce = false;

        List<Card> cards = new ArrayList<>(hand.getHand());

        for (Card card : cards) {
            boolean isAce = Objects.equals(card.value().getValue(), "ace");

            if (isAce) {
                hasAce = true;
            }
            score += card.value().getScore();

            if (isAce && (score - 11) > 10) {
                if(hasAce) {
                    score -= 10;
                } else {
                    score -= 10;
                    hasAce = false;
                }
            }
            else if (!isAce && hasAce && score > 21) {
                score -= 10;
                hasAce = false;
            }
        }

        return score;
    }
}
