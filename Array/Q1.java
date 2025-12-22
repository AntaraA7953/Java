import java.util.*;

public class Q1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of array:");
        int n = sc.nextInt();
        int[] A = new int[n];

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++)
            A[i] = sc.nextInt();

        // Print original array
        System.out.println("Original array:");
        for (int i = 0; i < n; i++)
            System.out.print(A[i] + " ");

        System.out.println();

        // Remove duplicates
        int newSize = n;   // logical size

        for (int i = 0; i < newSize; i++)
        {
            for (int j = i + 1; j < newSize; j++)
            {
                if (A[i] == A[j])
                {
                    for (int k = j; k < newSize - 1; k++)
                        A[k] = A[k + 1];

                    newSize--;
                    j--;
                }
            }
        }

        // Print array after removing duplicates
        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < newSize; i++)
            System.out.print(A[i] + " ");

        sc.close();
    }
}
