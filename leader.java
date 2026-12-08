import java.util.*;
public class leader
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            boolean flag=true;
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]<arr[j])
                {
                    flag=false;
                    break;
                }
            }
            if(flag)
            {
                result.add(arr[i]);
            }
        }
        System.out.println(result);
    }
}