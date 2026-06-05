package set;
import java.util.ArrayList;
import java.util.HashSet;
public class list_set {
	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(15);
		a.add(5);
		a.add(15);
		
		HashSet b=new HashSet(a);
		System.out.println(b);
	}

}
