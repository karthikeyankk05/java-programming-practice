import java.util.*;
public class palin
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            s=s.trim().toLowerCase();
            char[] arr = s.toCharArray();
            StringBuilder sb = new StringBuilder();
            for(char ch:arr)
            {
                if(Character.isLetter(ch))
                {
                    sb.append(ch);
                }
            }
            String s1 =sb.toString();
            sb.reverse();
            String s2 = sb.toString();
            if(s1.equals(s2))
            {
                System.out.println("Palindrome");
            }
            else
            {
                System.out.println("Not Palindrome");
            }
        }
    }
}