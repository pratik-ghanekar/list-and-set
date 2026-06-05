package set;
import java.util.HashSet;
import java.util.Iterator;

public class iterate {
	public static void main(String[] args) {
		HashSet<Integer> n =new HashSet<Integer>();
		n.add(20);
		n.add(30);
		n.add(15);
		n.add(10);
		
		Iterator itr=n.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}

}
