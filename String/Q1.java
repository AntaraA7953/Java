import java.util.*;
public class Q1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         String s = sc.nextLine();
         String r=" ";
         
         StringTokenizer st = new StringTokenizer (s," ");
         while(st.hasMoreTokens())
         {
            String w=st.nextToken();
            String rev="";
            for(int i =0;i<w.length();i++)
            {
                rev=w.charAt(i)+rev;
            }
            r=r+rev+" ";
         }
         System.out.println(r);
         
         }

    }
