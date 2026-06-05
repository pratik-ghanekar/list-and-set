package arraylist;

import java.util.ArrayList;

public class merge {
    public static void main(String[] args) {

        ArrayList<String> list1 = new ArrayList<String>();
        ArrayList<String> list2 = new ArrayList<String>();

        list1.add("A");
        list1.add("b");
        list1.add("c");
        list1.add("d");
        list2.add("Z");
        list2.add("y");
        list2.add("x");
        list2.add("w");

        list2.addAll(list1);

        System.out.println(list2);
    }
}
