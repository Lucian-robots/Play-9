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
    public static ArrayList<Cards> discardPile = new ArrayList<>();
    public static ArrayList<Cards> playerHand = new ArrayList<>();
    public static ArrayList<Cards> comHand = new ArrayList<>();
    public static int cardsFlip = 2;
    public static int playerTotal = 0;
    public static int computerTotal = 0;
    

    public static void main(String[] args) {
        makeDeck();
        makeHands(); 
        gameDriver();
    }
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
            playerHand.get(playerHand.size()-1).changeShown();
        }
    }
    public static void printHand() {
        int index = 0;
        for (int i = 0; i < 2; i++) {
            for (int z = 0; z < 4; z++) {
                System.out.print(playerHand.get(index) + "  ");
                index++;
            }
            System.out.println();
            //index++;
        }
    }
    public static String[][] quick;
    public static void flipCards(Cards card) {
        Scanner scanner = new Scanner(System.in); 
        System.out.println("You can flip " + cardsFlip + " this turn");
        System.out.println("Move the cursor with A and D to hover under cards and use W to select the card above the \"^\"");
        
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
        if (card.getNum() > -6) {
            System.out.println("Press \"w\" to select the card you want to replace with " + card);
            while (cardsFlipped < cardsFlip) {
                cardsFlip = 1;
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
                    System.out.println(RED+"Card replaced: " + playerHand.get(index) + ANSI_RESET ); 
                    hand[currentY-1][currentX] = card.getStr();
                    playerHand.remove(index);
                    playerHand.add(index, card);
                    cardsFlipped++;
                }
                else {
                    System.out.println(RED + "Invalid input" + ANSI_RESET);
                }
                hand[currentY][currentX] = "^";
                quick = hand;
            }
        }
        else {
            while (cardsFlipped < cardsFlip) {
            // make it here so it updates which card is flipped
            String[][] hand ={
            {playerHand.get(0).getStr(), " ", playerHand.get(1).getStr(), " ", playerHand.get(2).getStr(), " ", playerHand.get(3).getStr()},
            {" "," "," "," "," "," "," "," ",},
            {playerHand.get(4).getStr(), " ", playerHand.get(5).getStr(), " ", playerHand.get(6).getStr(), " ", playerHand.get(7).getStr()},
            {" "," "," "," "," "," "," "," ",}
            };
            quick = hand;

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
            quick = hand;
        }
        }   
        //System.out.print("\033[H\033[2J"); System.out.flush();
        cardsFlipped++;
        printHand();
    }
    public static void drawCard(String player) {
        if (player.equals("player")) {
            playerHand.add(deck.remove(0));
        }
        else {
            comHand.add(deck.remove(0));
        }
    }
    // now i need to make hand detection, computer player, and point adding method / also gameDriver
    public static void gameDriver() {
        discardPile.add(deck.remove(0));
        Cards drawnCard = new Cards(-1, false);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Play 9, enter 1. for rules or 2. to play!");
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("These are the rules: https://officialgamerules.org/game-rules/play-nine-the-card-game-of-golf-rules/");
        }
        else if (choice == 2) {
            System.out.println("At the beginning you have to flip 2 cards! ");
            flipCards(new Cards(-10, false));
            boolean PisOut = false;
            boolean CisOut = false;
            while (PisOut == false || CisOut == false) {
                System.out.println("1. Draw top card, 2. Draw from discard pile, 3. Check hand");
                int draw = scanner.nextInt();
                if (draw == 1) {
                    drawnCard = deck.remove(0);
                }
                else if (draw == 2) {
                    drawnCard = discardPile.remove(0);
                }
                else if (draw == 3) {
                    detectHand();
                }
                printHand();
                // print the card they got and either keep it or discard it 
                System.out.println("Do you want to keep the card: " + drawnCard + "?\t1. Keep it, 2. discard it");
                int quick = scanner.nextInt();
                if (quick == 1) {
                    System.out.println("You have to replace it with a new card");
                    flipCards(drawnCard);
                    // replace a previous card with a new card
                }
                else if (quick == 2) {
                    discardPile.add(drawnCard);
                    flipCards(new Cards(-100000, true));
                }
                else {
                    System.out.println("Invalid input so ima js make you discard it");
                    discardPile.add(drawnCard);
                }
                computerDriver();
            }
        }
        else {
            System.out.println("Invalid input!");
            gameDriver();
        }
    }
    // to add up later
    public static ArrayList<Integer> sum = new ArrayList<>();
    // to check for pairs of pairs
    public static ArrayList<Integer> sumToCheck = new ArrayList<>();
    // detect hand 
    public static void detectHand() {
        for (int i = 0; i < 4; i++) {
            for (int x = 0; x < 7; x++) {
                System.out.print(quick[i][x] + " ");
            }
            System.out.println();
        }
        // ts is easy, just check the top and bottom of each x index and check if they equal eachother and add it to an array of points  
        String c1;
        String c2;
        int player = 0;
        int currentX = 0;
        boolean isTrue;
        c1 = quick[0][currentX];
        c2 = quick[2][currentX];
        for (int z = 0; z < 4; z++) {
            if (c1.equals(c2)) {
                sumToCheck.add(Integer.parseInt(c1));
            } // add the int to add up later
            else {
                sum.add(Integer.parseInt(c1));
            }
        }
        for (int i = 0; i < sum.size(); i++) {
            player+=sum.get(i);
        }
        playerTotal+=player;
        
    }


    // computer player stuff here
    public static void computerDriver() {
        System.out.println("Computer turn");
        Cards c1 = new Cards(-1, true);
        // get the top card and then get it or sum
        c1 = discardPile.get(0);
        if (findCardC("tf", c1.getNum()) == 1) {
            keepCardCom(c1);
        }
        else {
            // draw from draw pile and check if it equals anything in the hand
            c1 = deck.get(0);
            if (findCardC("tf", c1.getNum()) == 1) {
                // keep it
                keepCardCom(c1);
            }
            else {
                //if the card is below 5, keep it
                if (c1.getNum() < 13) {
                    keepCardCom(c1);
                } // add it back to the discard pile
                else {
                    // discard the card
                    discardPile.add(c1);       
                }
            }
        }
    }

    public static ArrayList<Integer> addCom = new ArrayList<>();
    public static void comDetectHand() {
        for (int i = 0; i < 7; i++) {
            for (int z = 0; z < 2; z++) {
                if (z == 0) {
                    if (comArray[z][i].equals(comArray[z][i+1])) {
                        // nothing
                    }
                    else {
                        addCom.add(Integer.parseInt(comArray[z][i]));
                    }
                }
                else {
                    if (comArray[z][i].equals(comArray[z][i-1])) {
                        // nothing
                    }
                    else {
                        addCom.add(Integer.parseInt(comArray[z][i]));
                    }
                }
            }
        }
    }
    public static String[][] comArray;
    public static void comArray() {
        // update the comArray each time this plays
        String[][] compArray ={
            {comHand.get(0).getStr(), " ", comHand.get(1).getStr(), " ", comHand.get(2).getStr(), " ", comHand.get(3).getStr()},
            {comHand.get(4).getStr(), " ", comHand.get(5).getStr(), " ", comHand.get(6).getStr(), " ", comHand.get(7).getStr()},
        };
        comArray = compArray;
    }
    public static void randFlip() {
        int index = (int)(Math.random()*6);
        int y = 0;
        if (index >= 4) {
            y++;
        }
        comHand.get(index).showTrue();
        
    }
    // choosing where to put in the array
    public static void keepCardCom(Cards card) {
        int cardNum = card.getNum();
        Cards cardBlank = card;
        // use this later ^

        // need to do comArray(); every time we go to change the comArray
        comArray();
        for (int i = 0; i < 7; i+=2) {
            for (int p = 0; p < 2; p++) {
                if (p == 0) {
                    card.showTrue();
                    if (comArray[p][i].equals(card.getStr()) && !(comArray[p][i].equals(comArray[p+1][i]))) {
                        comHand.remove(i);
                        comHand.add((i/2), cardBlank);
                        comArray[p][i] = card.getStr();
                        card = new Cards(-1, false); 
                        break; 
                    }
                }
                // need to check if p is 0 or 1 to compare the correct things
                else {
                    if (comArray[p][i].equals(card.getStr()) && !(comArray[p][i].equals(comArray[p-1][i]))) {
                        comArray[p][i] = card.getStr();
                        comHand.remove(i);
                        comHand.add((i/2)+4, cardBlank);
                        card = new Cards(-1, false);
                        break;
                    }
                    else {
                        //keep checking
                    }
                }
            }
        }
        // so now that the cards value was changed to -1, check if it was (if it found a match and was placed somwhere else) 
        if (card.getNum() == -1) {
            if (cardNum < 6) {
                // find a card that doesn't have a match and is over 6 and then replace it with this card
                for (int i = 0; i < 7; i+=2) {
                    for (int g = 0; g < 2; g++) {
                        if (Integer.parseInt(comArray[g][i]) > 6) {
                            if (comArray[g][i].equals(comArray[g][(-1*i)+1])) {
                                // literraly don't do anything
                            }
                            else {
                                // make it the new
                                comArray[g][i] = card.getStr();
                            }
                        }
                    }
                }
            }
            else {
                discardPile.add(cardBlank);
            }
        }
    }

    // 1 = true, 0 = false, any other for index is just the index
    public static int findCardC(String input, int num) {
        if (input.equals("tf")) {
            for (int i = 0; i < comHand.size(); i++) {
                if (comHand.get(i).getNum() == num) {
                    return 1;
                }
            }
            return 0; 
        }
        else {
            for (int i = 0; i < comHand.size(); i++) {
                if (comHand.get(i).getNum() == num) {
                    return i;
                }
            }
            return -1;
        }
    }
} 

/*
4, 8, 9, 0

5, 9, 2, 12

*/
