public class Cards { 
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";
    
    public int cardNum;
    public String name;
    public boolean isShown;

    public Cards(int tempCardNum, boolean tempIsShown) {
        cardNum = tempCardNum;
        isShown = tempIsShown;
    }
    public int getNum() {
        return cardNum;
    }
    public boolean checkShown() {
        return isShown;
    }
    public void changeShown() {
        isShown = !isShown;
    }
    public void showTrue() {
        isShown = true;
    }
    public String getStr() {
        if (isShown == false) {
            return "?";
        }
        else {
            return String.valueOf(cardNum);
        }
    }


    @Override
    public String toString() {
        if (isShown == true) {
            return "" + cardNum + ANSI_RESET;
        }
        else {
            return YELLOW + "?" + ANSI_RESET;
        }
    }
}
// %28317qwe
// Blue 9