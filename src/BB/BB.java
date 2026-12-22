package BB;
import java.util.*;

public class BB {
	public static void main(String[] args) {
					 List<Integer> numbers=Arrays.asList(10,15,30,40,15,35);
					 numbers.stream()
					 .distinct()
			         .forEach(System.out::println);
	}
}

