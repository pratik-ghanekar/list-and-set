package arraylist;
import java.util.LinkedList;
import java.util.Collections;

public class sort {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<Integer>();

        list.add(10);
        list.add(5);
        list.add(8);

        Collections.sort(list);

        System.out.println(list);
    }
}
