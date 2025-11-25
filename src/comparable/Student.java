package comparable;

public class Student implements Comparable<Student> {
	String name;
	int age;
	int roll;
	
	public Student(String name, int age, int roll) {
		super();
		this.name = name;
		this.age = age;
		this.roll = roll;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", roll=" + roll + "]";
	}

	@Override
	public int compareTo(Student o) {
		Student s =(Student)o;
		return this.roll-s.roll;
	}
	
}
