import java.util.*;
public class Q2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         String s1 = sc.next();
         String s2=sc.next();
         int n1 = sc.nextInt();
         int n2 = sc.nextInt();
         String S4="";
         System.out.println(s1.equalsIgnoreCase(s2));
         String s3=s1.substring(s1.length()-n1-1);
         for(int i =0;i<n2;i++)
         {
S4=S4+s3;
         }
         System.out.println(S4);


    }
}         