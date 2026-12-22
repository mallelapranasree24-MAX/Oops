package PRANA1;
import java.util.function.Function;
public class PRANA1 {
	public static void main(String[] args) {
		Function<Integer, Integer> s = n -> n*n;
		
		System.out.println(s.apply(20));

	}

}
