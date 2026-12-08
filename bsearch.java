import java.util.*;
public class bsearch
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        int start=0,end=n-1;
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to search:");
        int key=sc.nextInt();
        while(start<=end)
        {
            int mid = (end+start)/2;
            if(arr[mid]==key)
                {
                    System.out.println(mid+1);
                    return;
                }
                else if(arr[mid]>key)
                {
                    end=mid-1;
                }
                else
                {
                    start=mid+1;
                }
        }
    }
}