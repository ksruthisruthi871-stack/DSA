import java.util.Scanner;

public class SecondHighDistinctEmpSlaryOptimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        
        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        int max=a[0],second=a[0];
        for(int i=0;i<n;i++){       //TIME COMPLEXITY = O(n)
            if(a[i]>max){
                second=max;
                max=a[i];
            }
            else if(a[i]>second && a[i]!=max){
                second=a[i];
            }
        }
        if(second==Integer.MIN_VALUE){
            System.out.println("Second highest distinct salary not found");
        }
        else{
            System.out.println("Second Highest Salary: "+second);
        }
    }
}