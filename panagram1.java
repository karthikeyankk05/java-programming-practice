import java.util.*;
public class panagram1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter the String:");
            String s=sc.nextLine().toLowerCase();
            int freq[]=new int[26];
            if(s.length()<26)
            {
                System.out.println("Not Panagram");
            }
            else
            {
                for(int i=0;i<s.length();i++)
                {
                    if(s.charAt(i)>='a' && s.charAt(i)<='z')
                    {
                        freq[s.charAt(i)-'a']++;
                    }
                }
                for(int x:freq)
                {
                    if(x==0)
                    {
                        System.out.println("Not a Panagram");
                        return;
                    }
                }
                System.out.println("Panagram");
            }
        }
    }
}
