import java.util.ArrayList;
import java.util.Collections;

public class driver {
    public static ArrayList<Cards> deck = new ArrayList<>();
    public static ArrayList<Cards> playerHand = new ArrayList<>();
    public static ArrayList<Cards> comHand = new ArrayList<>();
    public static int cardsFlip = 2;

    public static void main(String[] args) {
        makeDeck();
        deck.get(10).changeShown();
        System.out.println(deck+"\n\nSize: " + deck.size());
        makeHands();
        System.out.println("Player hand: " + playerHand);
        System.out.println("Com hand: " + comHand);
        printHand();
    }
    /*
    Eight each of the number cards 0 through 12 (96 cards total)
    Four Hole-in-One cards, worth −5 each
    */
    public static void makeDeck() {
        for (int i = 0; i < 8; i++) {
            for (int z = 0; z <= 12; z++) {
                Cards c1 = new Cards(z, true);
                deck.add(c1);
            }
        }
        for (int i = 0; i < 4; i++) {
            deck.add(new Cards(-5, true));
        }
        Collections.shuffle(deck);
    }
    public static void makeHands() {
        //
        for (int i = 0; i < 8; i++) {
            comHand.add(deck.remove(i));
            playerHand.add(deck.remove(i));
        }
    }
    public static void printHand() {
        int index = 0;
        for (int i = 0; i < 2; i++) {
            for (int z = 0; z < 4; z++) {
                System.out.print(playerHand.get(index) +"("+index+")"+ "\t");
                index++;
            }
            System.out.println();
            //index++;
        }
    }
    public static void flipCards() {
        System.out.println("You can flip " + cardsFlip + " this turn");
    }
}
