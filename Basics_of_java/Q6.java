import java.util.*;
public class Q6{
    public static void main(String[] args) {
        
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number 1:");
        int n1=sc.nextInt();
        for (int i=1;i<=n1;i++)
        {   for(int y=n1;y>i;y--)
        {
            System.out.print(" ");
        }
            for (int j=i;j>=1;j--)
            {
                System.out.print(j);
            }
            for(int k =2;k<=i;k++)
            {
            System.out.print(k);
            }
            System.out.println();
        }
        int n2=n1-1;
        for(int i=n2;i>=1;i--)
        {
            for(int j=n2;j>=i;j--)
            System.out.print(" ");
            for( int k=i;k>=1;k--)
            System.out.print(k);
            for(int m=2;m<=i;m++)
            System.out.print(m);
            System.out.println();

        }
        
    }
}