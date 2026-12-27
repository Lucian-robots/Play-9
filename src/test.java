import java.util.ArrayList;
public class test {
    public static void main(String[]args) {
        ArrayList<String> ting = new ArrayList<>();
        ting.add("Car");
        ting.add("Bike");
        ting.add("End");
        ting.remove(1);
        ting.add(1,"Hello");
        System.out.println(ting);
    }   
}
