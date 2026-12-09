import java.util.HashSet;
import java.util.Scanner;

public class TwoTraversalEqualsTargetOptimized {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        System.out.println("Enter Amount(Target):");
        int target=sc.nextInt();
         HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<n;i++){               //TIME COMPLEXITY = O(n)
            int b=target-a[i];

            if(set.contains(b)){
                System.out.println(b+" + "+a[i]+" = "+target);
                break;
            }
            set.add(a[i]);
           }
        }
    }