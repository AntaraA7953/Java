import java.util.*;
public class Q7{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number :");
        int n1=sc.nextInt();
        int n2=n1*n1;
        String n3=Integer.toString(n2);
        String n4=Integer.toString(n1);
        System.err.println(n3);
        System.err.println(n4);
        System.out.println(n4.substring(n3.length()-n4.length()-1));
        if(n4.equals(n4.substring(n3.length()-n4.length()-1)) )
        System.out.println("True");
        else
        System.out.println("False");
        }
}