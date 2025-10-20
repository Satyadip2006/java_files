package mul_in_Range;
import java.util.*;

class loopTest{
	
	public void mul_3var(int srange,int erange) {
		int c3=0,c4=0,c5=0;
		for(int i=srange;i<=erange;i++) {
			if (i%3==0)
				c3++;
			if(i%4==0)
				c4++;
			if(i%5==0)
				c5++;
		}
		System.out.println("Number of multiple of 3 within range:"+srange+"-"+erange+" is="+c3);
		System.out.println("Number of multiple of 4 within range:"+srange+"-"+erange+" is="+c4);
		System.out.println("Number of multiple of 5 within range:"+srange+"-"+erange+" is="+c5);
	}
	
	public void mul_1var(int srange,int erange) {
		int c=0;
		for(int i=srange;i<=erange;i++) {
			if (i%3==0)
				c++;
		}
		System.out.println("Number of multiple of 3 within range:"+srange+"-"+erange+" is="+c);
		c=0;
		for(int i=srange;i<=erange;i++) {
			if (i%4==0)
				c++;
		}
		System.out.println("Number of multiple of 4 within range:"+srange+"-"+erange+" is="+c);
		c=0;
		for(int i=srange;i<=erange;i++) {
			if (i%5==0)
				c++;
		}
		System.out.println("Number of multiple of 5 within range:"+srange+"-"+erange+" is="+c);
		
	}
	
}

public class range_count {
	public static void main(String[] args) {
		int srange,erange;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the start and end of range");
		srange=sc.nextInt();
		erange=sc.nextInt();
		
		loopTest obj =new loopTest();
		obj.mul_3var(srange, erange);
		System.out.println();
		obj.mul_1var(srange, erange);
        sc.close();

	}
}