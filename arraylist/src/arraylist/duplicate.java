package arraylist;
import java.util.ArrayList;
public class duplicate {
	public static void main(String[] args) {
		ArrayList<Integer> a=new ArrayList<Integer>();
		a.add(5);
		a.add(10);
		a.add(5);
		
		ArrayList<Integer> unique = new ArrayList<Integer>();
		 for(Integer n : a) {
			 if(!unique.contains(n)){
				 unique.add(n);
		 }
		 }
		 System.out.println(unique);
	}

}
