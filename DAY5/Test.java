package DAY5;
import java.util.Scanner;
public class Test {
    public static void main(String [] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the temperature");
        int n=sc.nextInt();
        if(n>=24) {
            System.out.println("it is a faren heat");
        }
        else {
            System.out.println("it is not a faren heat");
        }

    }
}
