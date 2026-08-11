package blackjack;

import java.util.ArrayList;

public class Hand {
    private final ArrayList<Card> cards = new ArrayList<>();

    public void addCard(Card card) {
        cards.add(card);
    }

    public ArrayList<Card> getCards() {
        return cards;
    }

    public int getValue() {
        int total = 0;
        int aces = 0;

        for (Card card : cards) {
            switch (card.getRank()) {
                case JACK, QUEEN, KING -> total += 10;
                case ACE -> {
                    total += 11;
                    aces++;
                }
                default -> total += card.getRank().getValue();
            }
        }
        while (total > 21 && aces > 0) {
            total -= 10;
            aces--;
        }

        return total;
    }

    public boolean isBlackjack() {
        return cards.size() == 2 && getValue() == 21;
    }

    public void clear() {
        cards.clear();
    }

}
