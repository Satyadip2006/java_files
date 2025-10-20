package polymorphism;

class P{
	
	public void add(int a) {
		int b=20;
		System.out.println(a+b);
	}
	
	public void add(int a,int b) {
		b=30;
		System.out.println(a+b);
	}
	
}

 class Ch extends P{
	
}
public class TestOverload {
	public static void main(String[] args) {
		Ch c=new Ch();
		c.add(12);
		c.add(12,30);
	}
}
