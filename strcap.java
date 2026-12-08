import java.util.*;

public class strcap 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String str = sc.nextLine();
            String arr[] = str.split(" ");
            for (int i = 0; i < arr.length; i++) 
            {
                String s = " ";
                for (int j = 0; j < arr[i].length(); j++) 
                {
                    char ch = arr[i].charAt(j);
                    if (j == 0 || j == arr[i].length() - 1) 
                    {
                        s = s + Character.toUpperCase(ch);
                    } 
                    else 
                    {
                        s += ch;
                    }
                }
                System.out.println(s);
            }
        }
    }
}