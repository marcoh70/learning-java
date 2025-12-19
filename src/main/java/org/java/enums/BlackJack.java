package org.java.enums;

enum Suit{ CLUBS, DIAMOND, HEARTH, SPADE}
enum Rank{ AS, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, JACK, QUEEN, KING }
public class BlackJack {

    public static void main(String[] args) {

        Card card = new Card(Suit.CLUBS, Rank.JACK);
        System.out.println(card.getValue());
    }
}
