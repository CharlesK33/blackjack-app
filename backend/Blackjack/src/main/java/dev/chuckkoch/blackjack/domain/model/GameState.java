package dev.chuckkoch.blackjack.domain.model;

import dev.chuckkoch.blackjack.domain.enums.HandStatus;

public class GameState {
    private Hand playerHand;
    private Hand dealerHand;
    private Shoe shoe;
    private int playerScore;
    private HandStatus handStatus;

    public GameState(Hand playerHand, Hand dealerHand, Shoe shoe, int playerScore, HandStatus handStatus) {
        this.playerHand = playerHand;
        this.dealerHand = dealerHand;
        this.shoe = shoe;
         this.playerScore = playerScore;
         this.handStatus = handStatus;
    }

    public Hand getPlayerHand() {
        return playerHand;
    }

    public void setPlayerHand(Hand playerHand) {
        this.playerHand = playerHand;
    }

    public Hand getDealerHand() {
        return dealerHand;
    }

    public void setDealerHand(Hand dealerHand) {
        this.dealerHand = dealerHand;
    }

    public Shoe getShoe() {
        return shoe;
    }

    public void setShoe(Shoe shoe) {
        this.shoe = shoe;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }

    public HandStatus getHandStatus() {
        return handStatus;
    }

    public void setHandStatus(HandStatus handStatus) {
        this.handStatus = handStatus;
    }
}
