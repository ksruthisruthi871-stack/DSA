import java.util.Scanner;

public class SecondHighDistinctEmpSlaryBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];
        
        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
         for(int i=0;i<n-1;i++){            //TIME COMPLEXITY = O(n^2)
            for(int j=0;j<n-i-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        int max=a[n-1];
        for(int i=n-2;i>=0;i--){
            if(a[i]!=max){
                System.out.println("Second Highest Salary: "+a[i]);
                break;
            }
        }
    }
}