package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class array_subset_another {
    public static void display(int a[],int b[])
    {
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
            h.put(a[i],h.getOrDefault(a[i],0)+1);
        }
        for(Integer key:h.keySet())
        {
            System.out.println(key+"->"+h.get(key));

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
        int b[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            b[i]=sc.nextInt();
        }
        display(a,b);
    }
}
