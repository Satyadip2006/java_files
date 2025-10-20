class Animal{
	public void eat() {
		System.out.println("It eats food.");
	}
}
class dog extends Animal{
	public void behaviour() {
		System.out.println("It barks.");
	}
}
public class test {
	public static void main(String[] args) {
		dog d=new dog();
		d.behaviour();
		d.eat();
	}
}
