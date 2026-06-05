package arraylist;
import java.util.ArrayList;
import java.util.Vector;
import java.util.LinkedList;

public class combine {
    public static void main(String[] args) {

        ArrayList<String> al = new ArrayList<String>();

        al.add("Java");
        al.add("Python");

        Vector<String> v = new Vector<String>(al);

        LinkedList<String> ll = new LinkedList<String>(v);

        System.out.println("ArrayList = " + al);
        System.out.println("Vector = " + v);
        System.out.println("LinkedList = " + ll);
    }
}
