package hash_map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class frequency_of_ele_that_is_even {
    public static void even(int a[])
    {
        ArrayList<Integer> arr=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i:a)
        {
            map.put(i,map.getOrDefault(i,0)+1);
        }
        for(Integer key:map.keySet())
        {
            if(key%2==0)
            {
                if(map.get(key)>1)
                {
                    arr.add(key);
                }
            }
        }
        System.out.println(arr);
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
        even(a);

    }
}
