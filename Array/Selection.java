import java.util.*;
public class Selection
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
         int n = sc.nextInt();
    int [] A = new int[n];
    for(int i =0;i<n;i++)
{
    A[i]=sc.nextInt();
}
    System.out.println("Original array:");
        for (int i = 0; i < n; i++)
            System.out.print(A[i] + " ");   
    for(int i =0;i<n;i++)
    { int m=i;
        for(int j=i+1;j<n;j++)
        {
            if(A[j]>A[m])
            m=j;
        }
        int t=A[i];
        A[i]=A[m];
        A[m]=t;
    }

System.out.println("Sorted array:");
        for (int i = 0; i < n; i++)
            System.out.print(A[i] + " ");   

    }
}