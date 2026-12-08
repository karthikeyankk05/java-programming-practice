import java.util.*;

public class fl 
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n = sc.nextInt();
        int c =(int) Math.log10(n) + 1;
        System.out.println(c);
    }
}