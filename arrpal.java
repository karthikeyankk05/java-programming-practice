import java.util.*;
public class arrpal
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int l=0;
        int r=n-1;
        int temp=0;
        boolean b = true;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        while(l<r)
        {
            if(arr[l]!=arr[r])
            {
                System.out.println("Not Palindrome");
                b=false;
                break;
            }
            l++;
            r--;
        }
        if(b)
        {
            System.out.println("Palindrome");
        }
    }
}