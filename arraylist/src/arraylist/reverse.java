package arraylist;
import java.util.LinkedList;
import java.util.Collections;

public class reverse {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<Integer>();

        list.add(10);
        list.add(20);
        list.add(30);

        Collections.reverse(list);

        System.out.println(list);
    }
}
