package blackjack;

public class BlackjackGame {
    private Deck deck = new Deck();
    private final Hand dealerHand = new Hand();
    private final Hand playerHand = new Hand();

    public BlackjackGame() {
        deck.shuffle();
    }
    
    public void startRound() {
        playerHand.clear();
        dealerHand.clear();

        if (deck.getRemainingCards() < 15) {
            deck = new Deck();
            deck.shuffle();
            System.out.println("Deck has been shuffled.");
        }

        for (int i = 0; i < 2; i++) {
            dealerHand.addCard(deck.drawCard());
            playerHand.addCard(deck.drawCard());
        }
    }

    public void showDealerHand(boolean end) {
        if (end) {
            System.out.println("Dealer: " + dealerHand.getCards());
            System.out.println("Value: " + dealerHand.getValue());
        } else {
            Card visibleCard = dealerHand.getCards().get(0);

            System.out.println("Dealer: " + visibleCard);
            System.out.println("Value: " + visibleCard.getRank().getValue());
        }
    }

    public void showPlayerHand() {
        System.out.println("Player: " + playerHand.getCards());
        System.out.println("Value: " + playerHand.getValue());
    }
    
    public void playerHit() {
        playerHand.addCard(deck.drawCard());
    }

    public boolean playerIsBust() {
        return playerHand.getValue() > 21;
    }

    public void dealerHit() {
        while (dealerHand.getValue() < 17) {
            dealerHand.addCard(deck.drawCard());
        }
    }

    public boolean playerHas21() {
        return playerHand.getValue() == 21;
    }

    public boolean hasBlackjack() {
        return playerHand.isBlackjack() || dealerHand.isBlackjack();
    }

    public void printResult() {
        int playerValue = playerHand.getValue();
        int dealerValue = dealerHand.getValue();
        
        if (playerHand.isBlackjack() && dealerHand.isBlackjack()) {
            System.out.println("Both have blackjack! It's a tie.");
        } else if (playerHand.isBlackjack()) {
            System.out.println("Blackjack! You win!");
        } else if (dealerHand.isBlackjack()) {
            System.out.println("Dealer has blackjack! Dealer wins.");
        } else if (playerValue > 21) {
            System.out.println("You bust! Dealer wins.");
        } else if (dealerValue > 21) {
            System.out.println("Dealer goes bust! You win :)");
        } else if (playerValue > dealerValue) {
            System.out.println("You win!");
        } else if (dealerValue > playerValue) {
            System.out.println("Dealer wins!");
        } else System.out.println("It's a tie :/");
    }
}
