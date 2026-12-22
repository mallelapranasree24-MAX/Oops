package otp;
import java.util.function.Supplier;
import java.util.Random;

public class otp {
	public static void main(String[] args) {
		Supplier<Integer> random=() ->new Random().nextInt(2000);
		System.out.println(random.get());
	}
	

}
