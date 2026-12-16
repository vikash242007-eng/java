package DAY5;
import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {

        int size;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of array:");
        size = sc.nextInt();

        int[] array = new int[size];

        for (int i = 0; i < array.length; i++) {
            System.out.print("Enter the value of " + (i + 1) + ":");
            array[i] = sc.nextInt();
        }
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
        System.out.println("Sorted array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        sc.close();
    }
}
