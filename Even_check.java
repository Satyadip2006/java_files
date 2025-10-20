package Even_Odd;
import java.util.*;
public class Even_check {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number ");
	int num=sc.nextInt();
	if (num==0) {
		System.out.println("Zero");
	}
	else if(num%2==0) {
		System.out.println("The number is Even");
	}
	else {
		System.out.println("The number is Odd");
	}
    sc.close();

}
}
