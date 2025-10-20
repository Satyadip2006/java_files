import java.util.*;
import polymorphism.*;

public class Menu {
public static void main(String[] args) {
	int choice;
	Scanner sc=new Scanner(System.in);
	System.out.println("enter: \n1 to run override \n2 to run overload \n0 to exit");
	choice=sc.nextInt();
	if (choice ==0) {
		System.out.println("Program Ending.");
        sc.close();
		return;
	}
	else if (choice ==1) {
		TestOverride.main(args);
	}
	else if(choice==2) {
		TestOverload.main(args);
	}
	else{
		System.out.println("Wrong Choice");
	}
    sc.close();

	Menu.main(args);
}
}