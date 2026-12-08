import java.util.*;
public class sl
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            s = s.toLowerCase();
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            System.out.println("Largest Character");
            System.out.println(arr[arr.length-1]);
        }
    }
}