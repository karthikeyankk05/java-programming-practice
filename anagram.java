import java.util.*;
public class anagram
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter 1st String:");
            String s1=sc.nextLine().toLowerCase();
            System.out.println("Enter 2nd String:");
            String s2=sc.nextLine().toLowerCase();
            if(s1.length()!=s2.length())
            {
                System.out.println("Not a Anagram");
            }
            else
            {
                HashMap<Character,Integer> map1 = new HashMap<>();
                for(char c:s1.toCharArray())
                {
                    map1.put(c,map1.getOrDefault(c,0)+1);
                }
                HashMap<Character,Integer> map2 = new HashMap<>();
                for(char c:s2.toCharArray())
                {   
                    map2.put(c,map2.getOrDefault(c,0)+1);
                }
                if(map1.equals(map2))
                {
                    System.out.println("Anagram");
                }
                else
                {
                    System.out.println("Not a Anagram");
                }
            }
        }
    }
}