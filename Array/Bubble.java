import java.util.*;
    public class Bubble
    {
        public static void main(String[] args) 
        {
        Scanner sc=new Scanner (System.in);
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
{
    for(int j=0;j<n-i-1;j++)
    {
        if(A[j]>A[j+1])
        {
            int t=A[j];
            A[j]=A[j+1];
            A[j+1]=t;
        }
    }
}
System.out.println("Sorted array:");
        for (int i = 0; i < n; i++)
            System.out.print(A[i] + " ");   


   }
    }
