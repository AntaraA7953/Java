import java.util.*;
public class Q4 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] A = new int[n];

        for (int i = 0; i < n; i++)
            A[i] = sc.nextInt();

        int sum = sc.nextInt();
        Arrays.sort(A);
        
for(int i=0;i<n-2;i++){
    int l=i+1;
    int r=n-1;
    while(l<r)
    {
    int currSum = A[i] + A[l] + A[r];
if(currSum==sum)
{
    System.out.println("(" + A[i] + ", " + A[l] + ", " + A[r] + ")");
    l++;
    r--;
}
else if(currSum>sum)
    r--;
else
    l++;

}
    }
}
}