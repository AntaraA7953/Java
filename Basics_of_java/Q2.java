import java.util.*;
public class Q2
{
    public static void main (String args[])
    {int carry=0;
    String result="";
    Scanner sc =new Scanner (System.in);
    System.out.println("Enter a binary digit 1:");
    int a=sc.nextInt();
    System.out.println("Enter a binary digit 2:");
    int b=sc.nextInt();
    while (a!=0 || b!=0 || carry!=0)
    {
        int d1=a%10;
        int d2=b%10;
        int sum = d1+d2+carry;
        result=(sum%2)+result;
        carry=sum/2;
        a=a/10;
        b=b/10;

    }
    System.out.println(result);
    }
}