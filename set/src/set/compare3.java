package set;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class compare3 {
	public static void main(String[] args) {
		HashSet a=new HashSet();
		a.add(10);
		a.add(5);
		a.add(10);
		
		LinkedHashSet b= new LinkedHashSet();
		b.add(10);
		b.add(5);
		b.add(6);
		b.add(10);
		
		TreeSet c=new TreeSet();
		c.add(10);
		b.add(10);
		c.add(5);
		c.add(11);
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
		
	}

}
