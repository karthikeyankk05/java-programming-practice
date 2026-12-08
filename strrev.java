import java.util.*;
public class strrev
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            StringBuilder sb = new StringBuilder(s);
            System.out.println("Reversed String:" +" "+ sb.reverse().toString());
        }
    }
}