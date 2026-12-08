import java.util.*;
public class sw
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            String[] arr = s.split(" ");
            int count = 0;
            for(String s1: arr)
            {
                if(s1.equals(" ") || s1.equals(""))
                {
                    continue;
                }
                else
                {
                    count++;
                }
            }
            System.out.println(count+" Words");
        }
    }
}