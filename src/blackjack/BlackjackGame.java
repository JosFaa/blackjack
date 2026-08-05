package blackjack;

public class BlackjackGame {
    private Deck deck = new Deck();
    private final Hand dealerHand = new Hand();
    private final Hand playerHand = new Hand();

    public void startRound() {
        playerHand.clear();
        dealerHand.clear();

        deck = new Deck();
        deck.shuffle();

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
    
}
