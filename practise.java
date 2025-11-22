package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class practise {
    public void getmax(int a[])
    {
        int n=a.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
           map.put(a[i],map.getOrDefault(a[i],0)+1);
        }
        int max=Integer.MIN_VALUE;
        int key1=0;
        for(Integer key:map.keySet())
        {
            if(max<map.get(key))
            {
                max=map.get(key);
                key1=key;
            }
        }
        System.out.println(key1+" ->"+max);
    }
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
       int a[]=new int[n];
       for(int i=0;i<n;i++)
       {
           System.out.print("=>"+" ");
           a[i]=sc.nextInt();
       }
       practise f=new practise();
       f.getmax(a);

    }
}
