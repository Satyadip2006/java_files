package Assignment;
import java.util.*;
public class assgn3 {
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		int l=s.length();
		char[] name=new char[l];
		for(int i=0; i<l; i++)
			name[i]=s.charAt(i);

		//Swaping first char with last
		char temp=name[0];
		name[0]=name[l-1];
		name[l-1]=temp;

		System.out.println(name);
		sc.close();
	}
}