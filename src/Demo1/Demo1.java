package Demo1;

	interface Calculator{
		int multiply(int a,int b);
	}
	public class Demo1 {
		public static void main(String[] args) {
			Calculator c=(a,b)-> a*b;
				
			System.out.println(c.multiply(100,100));
		}
	}
	


