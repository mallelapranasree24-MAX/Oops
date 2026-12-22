package Demo2;
import java.util.function.Predicate;
public class Demo2 {



		public static void main(String[] args) {
			Predicate<Integer>result = marks -> marks >= 40;
			System.out.println("stedent 1" + result.test(10));
			System.out.println("stedent 2" + result.test(90));

	}
	}


