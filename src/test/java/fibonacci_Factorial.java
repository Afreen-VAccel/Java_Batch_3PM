import java.util.Scanner;
public class fibonacci_Factorial {
        public static void main(String[] args) {
            int n=10, first = 0, second = 1;

            System.out.println("Fibonacci Series:");

            for (int i = 1; i <= n; i++) {
                System.out.println(first + " ");

                int next = first + second;
                first = second;
                second = next;

            }

            int m=3;
            long factorial = 1;

            for (int i = 1; i <=m; i++) {
                factorial *= i;
            }

            System.out.println("Factorial = " + factorial);
        }
    }

