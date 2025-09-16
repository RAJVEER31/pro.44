import java.util.Arrays;
import java.util.Scanner;

public class MedianFinder {
    public static double findMedian(int[] arr) {
        Arrays.sort(arr);

        int n = arr.length;
        if (n % 2 == 1) {
            return arr[n / 2];
        } else {
            return (arr[(n / 2) - 1] + arr[n / 2]) / 2.0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];
        System.out.println("Enter " + n + " integers:");

        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }

        double median = findMedian(numbers);
        System.out.println("Median: " + median);

        scanner.close();
    }
}
