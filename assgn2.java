package Assignment;
import java.util.*;
class ABC{
    public int add(int a, int b){
        return a+b;
    }
}
public class assgn2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        ABC obj=new ABC();
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println(obj.add(a,b));
        sc.close();    }
}