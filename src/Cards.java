public class Cards {
    public int cardNum;
    public String name;

    public Cards(int tempCardNum) {
        cardNum = tempCardNum;
    }
    public int getNum() {
        return cardNum;
    }


    @Override
    public String toString() {
        return "Card: " + cardNum;
    }
}
