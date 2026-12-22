package PAD;
import java.util.*;

public class PAD{
				 public static void main(String[] args) {
					 List<Integer> numbers=Arrays.asList(10,12,30,4,15,35);
					 numbers.stream()
					 .sorted()
			         .forEach(System.out::println);
					 System.out.println("\n");
					 numbers.stream()
					 .sorted(Comparator.reverseOrder())
					 .forEach(System.out::println);
					 
			}

}
