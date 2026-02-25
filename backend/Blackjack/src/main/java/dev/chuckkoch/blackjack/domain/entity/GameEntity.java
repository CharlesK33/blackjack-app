package dev.chuckkoch.blackjack.domain.entity;

import dev.chuckkoch.blackjack.domain.model.Shoe;

public class GameEntity {
    private int playerScore;
    private Shoe shoe;

    public GameEntity(int playerScore, Shoe shoe) {
        this.playerScore = playerScore;
        this.shoe = shoe;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }

    public Shoe getShoe() {
        return shoe;
    }

    public void setShoe(Shoe shoe) {
        this.shoe = shoe;
    }
}
