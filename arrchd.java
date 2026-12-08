import java.util.*;
public class arrchd
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        char[] arr=new char[n];
        boolean [] arr1 =new boolean[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.next().charAt(0);
        }
        for(int i=0;i<n;i++)
        {
            int count = 1;
            if(arr1[i]!=true)
            {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                    arr1[j]=true;
                }
            }
            // System.out.println(arr[i] + " " + count);
        }
    }
    for(int k = 0 ; k < n ; k++)
        {
            if(arr1[k]==true)
            {
                System.out.println(arr[k] + " " + "is the first duplicate element");
                break;
            }
        }
    }
}