package comparable;

import java.util.Arrays;

public class Test {

	public static void main(String[] args) {
		Student s1= new Student("Ram Ji", 7000,1);
		Student s2= new Student("Sita Ji", 7500,2);
		Student s3= new Student("Laxman Ji", 6000,3);
		Student s4= new Student("Hanuman Ji", 5000,4);
		
		Student[] s= {s1,s2,s3,s4};
		Arrays.sort(s);
		for(Student t:s) {
			System.out.println(t);
		}
		
		System.out.println("==================================");
		for(Student t:s) {
			if(t.roll%2!=0)continue;
			System.out.println(t);
		}
	}

}
