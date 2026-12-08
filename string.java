import java.util.*;
public class string
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        String s = "hello   World";
        System.out.println(s.length());
        System.out.println(s.charAt(0));
        System.out.println(s.substring(0,2));
        System.out.println(s.trim());
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());
        System.out.println(s.indexOf('W'));
        System.out.println(s.replace('h','w'));
        System.out.println(s.startsWith("h"));
        System.out.println(s.endsWith("l"));
    }
}