package blackjack;

public class Main {
    public static void main(String[] args) {
        BlackjackGame game = new BlackjackGame();
        
        game.startRound();
        game.showDealerHand(false);
        System.out.println();
        game.showPlayerHand();

    }
}
