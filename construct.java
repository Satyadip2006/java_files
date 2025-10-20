package polymorphism;

class Test_Overload{
	public Test_Overload() {
		System.out.println("it's the constructor call");
	}
	public void mul(int a) {
		System.out.println(a*a);
	}
	
}
public class construct {
	public static void main(String[] args) {
		Test_Overload obj = new Test_Overload();
		obj.mul(5);
}
}
