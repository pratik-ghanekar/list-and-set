package arraylist;
import java.util.Vector;
public class vector {
	public static void main(String[] args) {
		Vector<String> list =new Vector<String>();
		list.add("pratik");
		list.add("abhi");
		list.add("vipulya");
		
		for (String s: list) {
			System.out.println(s);
		}
	}

}
