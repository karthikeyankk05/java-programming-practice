import java.util.*;
public class anagram1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter 1st String:");
            String s1=sc.nextLine().toLowerCase();
            System.out.println("Enter 2nd String:");
            String s2=sc.nextLine().toLowerCase();
            int freq[]=new int[26];
            if(s1.length()!=s2.length())
            {
                System.out.println("Not a Anagram");
            }
            else
            {
                for(int i=0;i<s1.length();i++)
                {
                    freq[s1.charAt(i)-'a']++;
                    freq[s2.charAt(i)-'a']--;
                }
                for(int x:freq)
                {
                    if(x!=0)
                    {
                        System.out.println("Not a Anagram");
                    }
                }
                System.out.println("Anagram");
            }
        }
    }
}
