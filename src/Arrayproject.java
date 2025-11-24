import java.util.*;
public class Arrayproject {
    public static void main() {
        Scanner obj = new Scanner(System.in);
        System.out.println("how many days to calculate the temperature");
        int n = obj.nextInt();
        int arr[] = new int[n];
        int sum = 0;
        int avg = 0;
        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
        }
        avg = sum / n;
        System.out.println("The average temperature is :" + avg);
    }
}
