package arraylist;

import java.util.ArrayList;

public class compare {
    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<Integer>();
        ArrayList<Integer> list2 = new ArrayList<Integer>();

        list1.add(10);
        list2.add(10);

        System.out.println(list1.equals(list2));
    }
}
