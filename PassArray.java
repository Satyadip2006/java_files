package ArrayParameter;

import java.util.Scanner;

class another{
	public another(int arr[],int n) {
		for(int i=0;i<n;i++) {
			arr[i]=(i+1)*5;
		}
		for(int i=0;i<n;i++) {
			System.out.println(arr[i]);
		}
	}
}
public class PassArray {
	public static void main(String[] args) {
		Scanner scanner= new Scanner(System.in);
		System.out.println("Enter size of array");
		int n=scanner.nextInt();
		int arr[]=new int[n];
		new another(arr,n);
		scanner.close();
	}
}
