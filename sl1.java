import java.util.*;
public class sl1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            s = s.toLowerCase();
            char ch = s.charAt(0);
            for(int i=0;i<s.length();i++)
            {
                if(ch<s.charAt(i))
                {
                    ch=s.charAt(i);
                }
            }
            System.out.println("Largest Character:");
            System.out.println(ch);
        }
    }
}