import java.util.*;
public class ardup
{
    public static int[] removedup(int arr[])
    {
        ArrayList<Integer> ar = new ArrayList<>();
        for(int i=0;i<arr.length;i++)
        {
            if(!ar.contains(arr[i]))
            {
                ar.add(arr[i]);
            }
        }
        int arr1[] = new int[ar.size()];
        for(int i=0;i<ar.size();i++)
        {
            arr1[i]=ar.get(i);
        }
        return arr1;
    }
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
        System.out.println(Arrays.toString(removedup(arr)));
    }
}