package hash_map;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class index_at_element_present {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        HashMap<Integer, ArrayList<Integer>> m=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            if(m.containsKey(a[i])==true)
            {
                ArrayList<Integer> arr=m.get(a[i]);
                arr.add(i);
                m.put(a[i],new ArrayList<>(arr));

            }
            else{
                ArrayList<Integer> arr=new ArrayList<>();
                arr.add(i);
                m.put(a[i],arr);
            }
        }
        for(Integer key:m.keySet())
        {
            System.out.println(key+"->"+m.get(key));
        }
    }
}
