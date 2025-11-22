package hash_map;
import java.util.HashMap;
import java.util.Scanner;

public class subarray_sum_equals_k {
    public static int sum_equal(int a[],int k)
    {
        HashMap<Integer,Integer> m=new HashMap<>();
        int sum=0;
        int ans=0;
        m.put(0,1);
        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];
            ans+=m.getOrDefault((sum-k),0);
            m.put(sum,(m.getOrDefault(sum,0)+1));
        }
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        System.out.println(sum_equal(a,k));

    }
}
