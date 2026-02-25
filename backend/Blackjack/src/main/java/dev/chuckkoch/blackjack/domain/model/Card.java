package dev.chuckkoch.blackjack.domain.model;

import dev.chuckkoch.blackjack.domain.enums.Suit;
import dev.chuckkoch.blackjack.domain.enums.Value;

public record Card(Suit suit, Value value) {
}
