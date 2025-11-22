package hash_map;

import java.util.Scanner;

public class largest_subarray_0_sum {
    public static void largest(int a[])
    {
        int n=a.length;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                int sum=0;
                for(int k=i;k<=j;k++)
                {
                    System.out.print(a[k]+" ");
                    sum+=a[k];
                }

                System.out.println();
                System.out.print("->"+sum);
            }


        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        largest(a);
    }
}

