package org.java.enums;

public class Card {

    private Suit suit;
    private Rank rank;

    public Card (Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;

    }

    public int getValue () {
        return switch (this.rank) {
            case JACK, QUEEN, KING -> 10;
            default -> this.rank.ordinal() + 1;
        };
    }
}
