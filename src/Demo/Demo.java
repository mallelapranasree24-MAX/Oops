package Demo;


 interface Calculator{
	int add(int a,int b);
}
public class Demo {
	public static void main(String[] args) {
		Calculator c=(a,b)->{
			return a+b;
			
		};
		System.out.println(c.add(100,100));
	}
}



