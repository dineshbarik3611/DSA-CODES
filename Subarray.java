import java.util.*;

public class Subarray{
    
    public static void main(String[] args){
        int arr[];
        int s;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array...");
        s = sc.nextInt();
         arr = new int [s];
        System.out.println("Enter the array element: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("subarray are....");
        
        int max = arr[0];

        for(int sum=0; sum<arr.length; sum++){
            for(int j=sum ; j<arr.length; j++){
                sum = sum + arr[j];
                System.out.println("Sum: "+sum);
                if(max<sum){
                    max = sum; 
                }
                for(int k=sum; k<=j; k++){
                    
                }
                System.out.println();
                System.out.println(sum);

                
                sc.close();
            }
                            System.out.println("MAX:"+max);
        }

    }
}