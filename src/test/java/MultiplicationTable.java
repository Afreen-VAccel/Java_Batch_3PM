import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input from user
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // Loop for table (1 to 10)
        for (int i = 1; i <= 12; i++) {

            System.out.println(num + " x " + i + " = " + (num * i));
        }

        sc.close();
    }
}