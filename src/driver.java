import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class driver {
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";

    public static ArrayList<Cards> deck = new ArrayList<>();
    public static ArrayList<Cards> playerHand = new ArrayList<>();
    public static ArrayList<Cards> comHand = new ArrayList<>();
    public static int cardsFlip = 2;

    public static void main(String[] args) {
        makeDeck();
        //deck.get(10).changeShown();
        System.out.println(deck+"\n\nSize: " + deck.size());
        makeHands();
        System.out.println("Player hand: " + playerHand);
        System.out.println("Com hand: " + comHand);
        printHand();
        
        flipCards();
    }
    /*
    Eight each of the number cards 0 through 12 (96 cards total)
    Four Hole-in-One cards, worth −5 each
    */
    public static void makeDeck() {
        for (int i = 0; i < 8; i++) {
            for (int z = 0; z <= 12; z++) {
                Cards c1 = new Cards(z, false);
                deck.add(c1);
            }
        }
        for (int i = 0; i < 4; i++) {
            deck.add(new Cards(-5, false));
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
                System.out.print(playerHand.get(index));
                index++;
            }
            System.out.println();
            //index++;
        }
    }

    public static void flipCards() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("You can flip " + cardsFlip + " this turn");

        System.out.println("Move the cursor with A and D to hover under cards and use W to select the card above the \"^\"");
        // for 8, if the card is flipped over, then display the num, if not, display the ? i have NO clue how to do ts
        // use the actual toString?
        // make a getter with the char return type to print the ting
        //nvm, i keep forgetting its a 2d array of Strings
        /*
        String c1 = String.valueOf(playerHand.get(0).getNum());
        String c2 = String.valueOf(playerHand.get(1).getNum());
        String c3 = String.valueOf(playerHand.get(2).getNum());
        String c4 = String.valueOf(playerHand.get(3).getNum());
        String c5 = String.valueOf(playerHand.get(4).getNum());
        String c6 = String.valueOf(playerHand.get(5).getNum());
        String c7 = String.valueOf(playerHand.get(6).getNum());
        String c8 = String.valueOf(playerHand.get(7).getNum());
        */

        int cardsFlipped = 0;
        char prevChar = ' ';
        //max X is 6
        int currentX = 0;
        // max y is 3
        int currentY = 1;
        //System.out.println("c1: " + c1 + "_");
        Cards cardSelected = new Cards(-1, true);
        int cardSelectedInt = -1;

        String toMove = " ";
        while (cardsFlipped < cardsFlip) {
            // make it here so it updates which card is flipped
            String[][] hand ={
            {playerHand.get(0).getStr(), " ", playerHand.get(1).getStr(), " ", playerHand.get(2).getStr(), " ", playerHand.get(3).getStr()},
            {" "," "," "," "," "," "," "," ",},
            {playerHand.get(4).getStr(), " ", playerHand.get(5).getStr(), " ", playerHand.get(6).getStr(), " ", playerHand.get(7).getStr()},
            {" "," "," "," "," "," "," "," ",}
            };

            hand[currentY][currentX] = "^";
            for (int i = 0; i < 4; i++) {
                for (int z = 0; z < 7; z++) {
                    System.out.print(hand[i][z]);
                }
                System.out.println();
            }
            System.out.print("move: ");
            toMove = scanner.nextLine();
            //toMove = scanner.nextLine();
            System.out.println();
            hand[currentY][currentX] = " ";
            if (toMove.equals("d")) {
                if (currentX == 6 && currentY == 1) {
                    currentX = 0;
                    currentY = 3;
                }
                else if (currentX == 6 && currentY == 3) {
                    currentX = 0;
                    currentY = 1;
                }
                else {
                    currentX+=2;
                }
            }
            else if (toMove.equals("a")) {
                if (currentX == 0 && currentY == 3) {
                    currentX = 6;
                    currentY = 1;
                }
                else if (currentX == 0 && currentY == 1) {
                    currentX = 6;
                    currentY = 3;
                }
                else {
                    currentX-=2;
                }
            }
            else if (toMove.equals("w")) {
                int index = 0;
                if (currentY == 1) {
                    if (currentX == 0) {
                        index = 0;
                    }
                    else {
                        index = currentX / 2;
                    }
                }
                else {
                    // Y = 3
                    // X is changed now xd
                    if (currentX == 0) {
                        index = 4;
                    }
                    else {
                        index = (currentX / 2) + 4; 
                    }
                } // this needs fixed or sum
                playerHand.get(index).changeShown(); 
                //cardSelected = playerHand.get(index);
                //cardSelected.changeShown();
                System.out.println(RED+"Card Flipped: " + playerHand.get(index) + "\nINDEX: "+ index + ANSI_RESET );
                cardsFlipped++;
            }
            else {
                System.out.println(RED + "Invalid input" + ANSI_RESET);
            }
            hand[currentY][currentX] = "^";
        }
        //System.out.print("\033[H\033[2J"); System.out.flush();
        cardsFlipped++;
        printHand();
    }
    
} 

/*
4, 8, 9, 0

5, 9, 2, 12

*/
