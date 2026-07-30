public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();
        System.out.println(deck.getRemainingCards());
        deck.shuffle();
        System.out.println(deck.drawCard());
        System.out.println(deck.getRemainingCards());
    }
    
}
