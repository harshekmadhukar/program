package comparator;

import java.util.Comparator;

public class SortById implements Comparator<Emp> {
	@Override
	public int compare(Emp o1, Emp o2) {
		return o1.age-o2.age;
	}
}

