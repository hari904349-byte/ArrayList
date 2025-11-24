import java.util.Scanner;

public class Arrayproject2 {
    public static void printpairs(int arr[]){
        for(int i=0;i<arr.length;i++){
            if(i%2==0)
            System.out.println(arr[i]+" "+arr[i+1]);
        }
    }
    public static void reverse(int arr[]){
        for(int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String args[]){
        int[] arr={1,2,3,4,5,6};
    printpairs(arr);
    reverse(arr);


//                Scanner obj = new Scanner(System.in);
//                System.out.println("how many days to calculate the temperature");
//                int n = obj.nextInt();
//                int arr[] = new int[n];
//                int sum = 0;
//                int avg = 0;
//
//                for(int i=0; i<n;i++){
//                    System.out.print("Enter the high temperature of the "+i+" day :");
//                    arr[i]=obj.nextInt();
//                    sum = sum + arr[i];
//
//                }
//                int count=0;
//                avg = sum / n;
//                for(int i=0;i<n;i++){
//                    if(arr[i]>avg){
//                       count++;
//                    }
//                }
//                System.out.println("The average temperature is :" + avg);
//                System.out.println(count+" days temperature is above than average");
            }


    }

