package Encapsulation;

import java.util.Scanner;

class Stu{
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
public class testProg {
	public static void main(String[] args) {
		Stu st=new Stu();
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter name of student");
		String name=scanner.next();
		System.out.println("Enter age");
		int age=scanner.nextInt();
		System.out.println("Enter Roll_no");
		int Roll_no=scanner.nextInt();
		
		st.setName(name);
		st.setAge(age);
		st.setRoll_no(Roll_no);
		
		
		System.out.println("The details of student entered are-");
		System.out.println("Name- "+st.getName());
		System.out.println("Age- "+st.getAge());
		System.out.println("Roll_no- "+st.getRoll_no());
		
		scanner.close();
		
	}
}
