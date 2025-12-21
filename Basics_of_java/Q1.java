import java.util.*;
public class Q1{
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a single digit number:");
        int n=sc.nextInt();
        int n1=(10*n)+n;
        int n2=(n1*10)+n;
        System.out.println(n+"+"+n1+"+"+n2+"="+(n+n1+n2));
    }
}