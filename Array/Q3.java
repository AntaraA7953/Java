import java.util.*;
public class Q3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        int n = sc.nextInt();
    int [] A = new int[n];
    for(int i =0;i<n;i++)
{
    A[i]=sc.nextInt();
}
int r=sc.nextInt();
int l=0,h=n-1,f=0;
while(l<=h)
{
int m=(l+h)/2;
if(A[m]==r)
{
System.out.println("Search found");
f=1;
break;
}
if(A[m]<r)
l=m+1;
else
h=m-1;
}
if (f==0)
System.out.println("Search not found");

    }
}