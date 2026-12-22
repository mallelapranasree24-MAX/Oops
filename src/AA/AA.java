package AA;
import java.util.stream.*;
import java.util.*;

public class AA {
			 public static void main(String[] args) {
				 List<Integer> numbers=Arrays.asList(10,15,30,40,15,35);
				 numbers.stream()
				 .filter(n->n%2==0)
		.forEach(System.out::println);
		}
		}

