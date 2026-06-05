package set;
import java.util.HashSet;

public class remove {
	public static void main(String[] args) {
		HashSet<Integer> n=new HashSet<Integer>();
		n.add(10);
		n.add(20);
		n.add(15);
		n.add(5);
		n.remove(20);
		System.out.println(n);
	}

}
