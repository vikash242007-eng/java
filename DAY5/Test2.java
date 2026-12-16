package DAY5;
import java.util.Scanner;

public class Test2 {
    public static void main(String[] args) {

        int tem;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array value :");
        tem= sc.nextInt();

        int[] test = new int[tem];

        for (int i = 0; i < test.length; i++) {
            System.out.print("Enter the value of " + (i + 1) + ":");
            test[i] = sc.nextInt();
        }
        for (int i = 0; i < test.length; i++) {
            for (int j = i + 1; j < test.length; j++) {
                    if (test[i] > test[j]) {
                    int temp = test[i];
                    test[i]=test[j];
                    test[j] = temp;
                }
            }
        }
        System.out.println("Sorted array:");
       System.out.println(test[0] + " " +test[tem-1]);

        sc.close();
    }
}
