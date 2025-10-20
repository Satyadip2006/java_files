package polymorphism;

class parent{
	
	public void add(int a) {
		int b=20;
		System.out.println(a+b);
	}

}
 class child extends parent{
	public void add(int a) {
		int b=30;
		System.out.println(a+b);
	}
}
 
public class TestOverride {
	public static void main(String[] args) {
		child ch =new child();
		ch.add(12);
	
	}
}
