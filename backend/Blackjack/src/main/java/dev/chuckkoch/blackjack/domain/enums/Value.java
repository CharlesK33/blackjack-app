package dev.chuckkoch.blackjack.domain.enums;

public enum Value {
    ACE("ace", 11), TWO("two", 2), THREE("three", 3),
    FOUR("four", 4), FIVE("five", 5), SIX("six", 6),
    SEVEN("seven", 7), EIGHT("eight", 8), NINE("nine", 9),
    TEN("ten", 10), JACK("jack", 10), QUEEN("queen", 10),
    KING("king", 10);

    private final String value;
    private final int score;

    Value(String value, int score) {
        this.value = value;
        this.score = score;
    }

    public String getValue() {
        return value;
    }

    public int getScore() {
        return score;
    }
}
