package Encapsulation;

import java.util.Scanner;

class Student{
	public int id;
	private String name;
	private int age;
	private int Roll_no;
	
	public String getName() {
		return name;
	}
	public int getAge() {
		return age;
	}
	public int getRoll_no() {
		return Roll_no;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public void setRoll_no(int Roll_no) {
		this.Roll_no=Roll_no;
	}
}
public class MainFunc {
	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		Student student1=new Student();
		Student student2=new Student();
		int id,age,Roll_no;
		String name;
		System.out.println("Enter id of student 1");
		id=scanner.nextInt();
		System.out.println("Enter name");
		name=scanner.next();
		System.out.println("Enter age");
		age=scanner.nextInt();
		System.out.println("Enter Roll_no");
		Roll_no=scanner.nextInt();
		
		student1.id=id;//public variable-can be access directly
		student1.setName(name);//private variable- can be access through setter
		student1.setAge(age);
		student1.setRoll_no(Roll_no);
		
		System.out.println("Enter id of student 2");
		id=scanner.nextInt();
		System.out.println("Enter name");
		name=scanner.next();
		System.out.println("Enter age");
		age=scanner.nextInt();
		System.out.println("Enter Roll_no");
		Roll_no=scanner.nextInt();
		
		student2.id=id;
		student2.setName(name);
		student2.setAge(age);
		student2.setRoll_no(Roll_no);
	
		
		System.out.println("Details of student1");
		System.out.println("id= "+student1.id);//public variable-can access directly
		System.out.println("name- "+student1.getName());//private variable-can bet access through getter
		System.err.println("age- "+student1.getAge());
		System.out.println("Roll-no- "+student1.getRoll_no());
		
		
		System.out.println("Details of student2");
		System.out.println("id= "+student2.id);//public variable-can access directly
		System.out.println("name- "+student2.getName());//private variable-can bet access through getter
		System.err.println("age- "+student2.getAge());
		System.out.println("Roll-no- "+student2.getRoll_no());
		
		scanner.close();    
		
		
		//THANK YOU FOR WATCHING!!!
		
	}
	
}
