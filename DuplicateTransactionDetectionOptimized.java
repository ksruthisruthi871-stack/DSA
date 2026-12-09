import java.util.HashSet;
import java.util.Scanner;

public class DuplicateTransactionDetectionOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter elements:");          //TIME COMPLEXITY = O(n)
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        HashSet<Integer> seen=new HashSet<>();
        HashSet<Integer> duplicates=new HashSet<>();

        for(int i=0;i<n;i++){
            if(!seen.add(a[i])){
                duplicates.add(a[i]);
            }
        }

        System.out.println("Duplicate IDs: "+duplicates);
    }
}