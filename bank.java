package Bank_;

import java.util.*;

public class bank {
	public static void main(String[] args) {
		Accounts amit= new Accounts(1, 12005, "Amit", 12000);
		Accounts anish= new Accounts(2, 12006, "Anish", 12000);
		Accounts ansh= new Accounts(3, 12007, "Ansh", 1150);
		Accounts aman = new Accounts(4, 12008, "Aman", 10500);
		
		List<Accounts> list =new ArrayList<Accounts>();
		list.add(aman);
		list.add(ansh);
		list.add(anish);
		list.add(amit);
		double max=0;
		
		for(Accounts x: list) {
			if(max<x.getBalance()) {
				max=x.getBalance();
			}
		}
		
		System.out.println("The accounts with maximum balance are:-");
		for(Accounts x: list) {
			if(max==x.getBalance()) {
				System.out.println("Account holder name: "+x.getName()+" with balance: "+x.getBalance());
			}
		}
	}
}
