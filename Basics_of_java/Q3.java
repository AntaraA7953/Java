import java.util.*;
public class Q3
{
    public static void main (String args[])
    {
        String hex="";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number in decimal:");
        int n=sc.nextInt();
        while (n != 0)
{
    int rem = n % 16;
    char digit;

    if (rem > 9)
        digit = (char)('A' + rem - 10);
    else
        digit = (char)(rem + '0');

    hex = digit + hex;
    n = n / 16;
}

System.out.println(hex);

    }
}