package dev.chuckkoch.blackjack.domain.entity;

public class UserEntity {
    private int playerScore;

    public UserEntity(int playerScore) {
        this.playerScore = playerScore;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public void setPlayerScore(int playerScore) {
        this.playerScore = playerScore;
    }
}
