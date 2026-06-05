package arraylist;
import java.util.Vector;

public class update {
    public static void main(String[] args) {

        Vector<String> v = new Vector<String>();

        v.add("Java");
        v.add("Python");

        v.set(1, "c++");

        System.out.println(v);
    }
}