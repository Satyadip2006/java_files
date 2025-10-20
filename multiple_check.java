package mul_in_Range;
import java.util.*;

class mult_in_range{
	public void mult(int choice,int srange,int erange) {
		if(choice==0)
			return;
		choice--;
		int c=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number");
		int num=sc.nextInt();
		for(int i=srange;i<=erange;i++) {
			if (i%num==0)
				c++;
		}
		mult(choice,srange,erange);

		System.out.println("Number of multiple of "+num+" within range:"+srange+"-"+erange+" is="+c);
		sc.close();
		return;	
	}
}
public class multiple_check {
	public static void main(String[] args) {
		int srange,erange,choice;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of times you want to check");
		choice=sc.nextInt();
		
		System.out.println("enter the start and end of range");
		srange=sc.nextInt();
		erange=sc.nextInt();
		
		mult_in_range obj=new mult_in_range();
		obj.mult(choice, srange, erange);
        sc.close();

	}
}
