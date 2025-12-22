import java.util.*;
    public class Insertion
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
        for(int i=1;i<n;i++)
                {
                    int j =i-1;
                    int key=A[i];
                    while(j>=0 && A[j]>key)
                    {
                        A[j+1]=A[j];
                        j--;
                    }
                    A[j+1]=key;
                 }
            
System.out.println("Sorted array:");
        for (int i = 0; i < n; i++)
            System.out.print(A[i] + " ");
        }
    }         