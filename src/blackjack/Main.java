package blackjack;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BlackjackGame game = new BlackjackGame();

        boolean playAgain = true;
        
        while (playAgain) {
            game.startRound();
            game.showDealerHand(false);
            System.out.println();
            game.showPlayerHand();
    
            if (!game.hasBlackjack()) {
                while (!game.playerIsBust() && !game.playerHas21()) {
                    System.out.println("hit or stand (h/s)?");
                    String choice = scanner.nextLine().trim().toLowerCase();
        
                    if (choice.equals("h") || choice.equals("hit")) {
                        game.playerHit();
                        game.showPlayerHand();
                    } else if (choice.equals("s") || choice.equals("stand")) {
                        break;
                    } else System.out.println("Please enter hit or stand");
                }
                if (!game.playerIsBust()) {
                    game.dealerHit();
                }
            }
    
            System.out.println();
            game.showDealerHand(true);
            game.printResult();

            String answer;

            do {
                System.out.println("Play again? (y/n)");
                answer = scanner.nextLine().trim().toLowerCase();
            } while (!answer.equals("y") && !answer.equals("n"));
            
            playAgain = answer.equals("y");
            System.out.println();
            System.out.println();
        }
        scanner.close();
    }
}
