package Inheritance;
class Animal{
	void eat() {
		System.out.println("This animal eats food.");
	}
}

class Dogs extends Animal{
	void bark() {
		System.out.println("the dog barks.");
	}
}

public class testpr {
	public static void main(String[] args) {
		Dogs d= new Dogs();
		d.eat();//inherited from Animal class
		d.bark();//defined in Dogs class
		
		
		
	}
}
