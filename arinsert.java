import java.util.*;
public class arinsert
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the position to insert the element:");
        int pos=sc.nextInt();
        System.out.println("Enter the element to insert:");
        int ele=sc.nextInt();
        int[] arr1=new int[n+1];
        for(int i=0;i<n+1;i++)
        {
            if(i<pos-1)
            {
                arr1[i]=arr[i];
            }
            else if(i==pos-1)
            {
                arr1[i]=ele;
            }
            for(int j=pos;j<n+1;j++)
            {
                arr1[j]=arr[j-1];
            }
        }
        System.out.println("Array after inserting the element:");
        for(int element: arr1)
        {
            System.out.print(element + " " );
        }
    }
}