import java.util.Scanner;

public class DuplicateTransactionDetectionBrute {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length of array:");
        int n=sc.nextInt();
        int[] a=new int[n];

        System.out.println("Enter elements:");
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }

        System.out.println("Duplicates = ");

        for(int i=0;i<a.length;i++){
            boolean printed=false;

            for(int j=0;j<i;j++){           //TIME COMPLEXITY = O(n^2)
                if(a[i]==a[j]){
                    printed=true;
                    break;
                }
            }

            if(!printed){
                for(int j=i+1;j<a.length;j++){
                    if(a[i]==a[j]){
                        System.out.println(a[i]);
                        break;
                    }
                }
            }
        }
    }
}