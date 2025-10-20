package Assignment;
import java.util.*;
class college {
	public void college_name() {
		System.out.println("The student studies in Sharda University");
	}
}

class CSE extends college {
	private String name;
	private int id;

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name=name;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
	}

	public float percent12(float s1,float s2,float s3,float s4,float s5) {
		return (float)((s1+s2+s3+s4+s5)/5);
	}
	public float percent12(float s1,float s2,float s3,float s4,float s5, float s6) {
		return (float)((s1+s2+s3+s4+s5+s6)/6);
	}

	public void branch_name() {
		System.out.println("The student is in CSE Branch");
	}
}

public class assgn1 {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		CSE student=new CSE();
		float s1, s2, s3, s4, s5, s6, per=0;
		System.out.println("Enter the name of the student");
		String name=sc.next();
		System.out.println("Enter the ID of the student");
		int id=sc.nextInt();

		student.setName(name);//Encapsulation
		student.setId(id);//Encapsulaation

		System.out.println("Enter '1' if student had a sixth subject in class 12");
		int choice=sc.nextInt();
		System.out.println("Enter all the marks of subject in class 12");
		s1=sc.nextFloat();
		s2=sc.nextFloat();
		s3=sc.nextFloat();
		s4=sc.nextFloat();
		s5=sc.nextFloat();

		if (choice==1) {
			s6=sc.nextFloat();
			per=student.percent12(s1,s2,s3,s4,s5,s6);//Polymorphism
		}
		else {
			per=student.percent12(s1,s2,s3,s4,s5);//polymorphism
		}
		System.out.println();
		System.out.println();
		System.out.println("Student's Details:-");
		System.out.println("Naame-"+student.getName());//Encapsulation
		System.out.println("ID-"+student.getId());//Encapsulation
		System.out.println("Percentage in 12-"+per);
		student.branch_name();//Inheritance
		student.college_name();//inheritance
		sc.close();
	}
}