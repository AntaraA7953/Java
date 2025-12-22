import java.util.*;
public class Q3
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         String s1 = sc.next();
         StringBuffer sb=new StringBuffer (sc.next());
         System.out.println(s1.equalsIgnoreCase(sb.toString()));
         sb.reverse();
         System.out.println(sb.toString());
    }
}

