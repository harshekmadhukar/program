package comparator;

import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		Emp e1=new Emp("Harshek",25,101);
		Emp e2=new Emp("Madhukar",24,102);
		Emp e3=new Emp("Rishu",23,103);
		Emp e4=new Emp("Sinha",22,104);
		
		Emp[] e = {e1,e2,e3,e4};
		Arrays.sort(e,new SortById());
		for(Emp t:e) {
			System.out.println(t);
		}
		System.out.println("==========");
		Arrays.sort(e,new SortByName());
		for(Emp t:e) {
			System.out.println(t);
		}
	}

}
