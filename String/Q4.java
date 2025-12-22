import java.util.*;
public class Q4
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         String s1 = sc.next();
         String s2=sc.next();
         System.out.println(s2.equalsIgnoreCase(s1.substring(s1.length()-s2.length())));
    }
}