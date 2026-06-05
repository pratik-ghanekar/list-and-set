package arraylist;
import java.util.LinkedList;

public class Demo18 {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();

        list.add("Java");
        list.add("Python");

        int pos = list.indexOf("Python");

        System.out.println("Position = " + pos);
    }
}
