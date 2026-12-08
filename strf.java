import java.util.*;
public class strf
{
    public static void freq(String str)
    {
        LinkedHashMap<Character,Integer> m = new LinkedHashMap<>();
        for(int i=0;i<str.length();i++)
        {
            char c = str.charAt(i);
            if(m.containsKey(c))
            {
               m.put(c,m.get(c)+1);
            }
            else
            {
                m.put(c,1);
            }
        }
        for(char c:m.keySet())
        {
            System.out.println(c + " " + m.get(c));
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String str=sc.nextLine();
            freq(str);
        }
    }
}