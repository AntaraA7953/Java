import java.util.*;
public class Q5{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number 1:");
        int n1=sc.nextInt();
        System.out.println("Enter number 2:");
        int n2=sc.nextInt();
        String N1=Integer.toString(n1);
        String N2=Integer.toString(n2);
        String max = (N1.length()>N2.length())?N1:N2;
        String min = (N1.length()<N2.length())?N1:N2;
        int f=0;
        for(int i=0;i<min.length();i++)
        {
            char c=min.charAt(i);
            for(int j=0;j<max.length();j++)
            {
                if(c==max.charAt(j))
                {
                System.out.print("True");
                f=1;
                break;
                }

            }
            if (f==1)
            break;
       
        }
        System.out.println("False");
    }
}