package hash_map.hashset;

import java.util.HashSet;
import java.util.Scanner;

public class creation {
    public void creation(int a[])
    {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<a.length;i++)
        {
            set.add(a[i]);
        }
        for(Integer i:set)
        {
            System.out.print(i+" ");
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
        creation s=new creation();
        s.creation(a);



    }
}
