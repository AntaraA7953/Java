import java.util.*;
public class Q2
{
public static void main (String args[])
{
    Scanner sc = new Scanner (System.in);
    int n = sc.nextInt();
    int [] A = new int[n];
    for(int i =0;i<n;i++)
{
    A[i]=sc.nextInt();
}
int f=0;
int r=sc.nextInt();
for(int i=0;i<n;i++)
{
    if(A[i]==r)
    {
       f=1;
       break;
    }
}
if (f==1)
 System.out.println("True");
 else
  System.out.println("False");
}
}