package arraylist;
import java.util.ArrayList;
import java.util.Iterator;
public class iterator {
	public static void main(String[] args) {
		ArrayList n= new ArrayList();
		n.add(10);
		n.add(20);
		n.add(30);
		Iterator a=n.iterator();
		while(a.hasNext()) {
			System.out.println(a.next());
		}
		
	}

}
