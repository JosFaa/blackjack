package blackjack;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BlackjackGame game = new BlackjackGame();
        
        game.startRound();
        game.showDealerHand(false);
        System.out.println();
        game.showPlayerHand();

        while (!game.playerIsBust()) {
            System.out.println("hit or stand (h/s)?");
            String choice = scanner.nextLine().trim().toLowerCase();

            if (choice.equals("h") || choice.equals("hit")) {
                game.playerHit();
                game.showPlayerHand();
            } else if (choice.equals("s") || choice.equals("stand")) {
                break;
            } else System.out.println("Pleaser enter hit or stand");
        }

        if (!game.playerIsBust()) {
            game.dealerHit();
        }

        System.out.println();
        game.showDealerHand(true);
        game.printResult();

        scanner.close();
    }
}
