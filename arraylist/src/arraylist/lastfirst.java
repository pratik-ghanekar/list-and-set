package arraylist;
import java.util.LinkedList;
public class lastfirst {
	public static void main(String[] args) {
		LinkedList list=new LinkedList();
		list.add("a");
		list.add("b");
		list.add("c");
		list.add("d");
		System.out.println(list.getFirst());
		System.out.println(list.getLast());
		
	}

}
