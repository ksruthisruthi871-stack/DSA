import java.util.Scanner;

public class TwoTraversalEqualsTargetBrut {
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
        for(int i=0;i<a.length;i++){
            for(int j=0;j<i;j++){                   //TIME COMPLEXITY = O(n^2)
                if(a[i]+a[j]==target){
                    System.out.println(a[i]+" + "+a[j]+" = "+target);
                    break;
                }
            }
        }
    }
}