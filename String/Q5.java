import java.util.*;
public class Q5
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         String s1 = sc.next();
         String s2=sc.next();
         int f=0;
         for(int i =0;i<s2.length();i++)
         {
            char c=s2.charAt(i);
            for(int j=0;j<s1.length();j++)
            {
                if(c==s1.charAt(j))
                f=1;
                break;
            }
            if(f==0)
            
            break;
         }
      if(f==0)
            System.out.print("No full match");  
        else
         System.out.print("full match");  
    }
}