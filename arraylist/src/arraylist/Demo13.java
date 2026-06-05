package arraylist;

import java.util.LinkedList;

public class Demo13 {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<String>();

        list.add("A");
        list.add("C");

        list.add(1,"B");

        System.out.println(list);
    }
}
