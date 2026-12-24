import java.util.ArrayList;
import java.util.Collections;

public class driver {
    public static ArrayList<Cards> deck = new ArrayList<>();

    public static void main(String[] args) {
        makeDeck();
        System.out.println(deck+"\n\nSize: " + deck.size());
    }
    /*
    Eight each of the number cards 0 through 12 (96 cards total)
    Four Hole-in-One cards, worth −5 each
    */
    public static void makeDeck() {
        for (int i = 0; i < 8; i++) {
            for (int z = 0; z <= 12; z++) {
                Cards c1 = new Cards(z);
                deck.add(c1);
            }
        }
        for (int i = 0; i < 4; i++) {
            deck.add(new Cards(-5));
        }
        Collections.shuffle(deck);
    }   
}
