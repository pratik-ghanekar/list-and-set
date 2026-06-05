package arraylist;
import java.util.ArrayList;
import java.util.Vector;

public class demo {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();

        al.add("A");
        al.add("B");

        Vector<String> v = new Vector<String>(al);

        System.out.println(v);
    }
}