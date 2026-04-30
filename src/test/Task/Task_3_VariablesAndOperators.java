package Task;

public class Task_3_VariablesAndOperators {
        public static void main(String[] args) {
            // 1. Declare two integer variables
            int a = 10, b = 20;
            System.out.println("1. Integers: " + a + ", " + b);

            // 2. Declare double and integer
            double d1 = 15.5;
            int c = 5;
            System.out.println("2. Double: " + d1 + ", Integer: " + c);

            // 3. Declare character
            char letter = 'J';
            System.out.println("3. Character: " + letter);

            // 4. Declare boolean
            boolean isJavaFun = true;
            System.out.println("4. Boolean: " + isJavaFun);

            // 5. Print values of various types
            int iVal = 100;
            double dVal = 99.99;
            char cVal = 'A';
            boolean bVal = false;
            System.out.println("5. Combined: " + iVal + ", " + dVal + ", " + cVal + ", " + bVal);

            // 6. Display data type (Simulated via helper or manual labels)
            System.out.println("6. Data types: int, double, char, boolean");

            // 7. Add two integers
            int sumInt = a + b;
            System.out.println("7. Sum (int): " + sumInt);

            // 8. Subtract two doubles
            double subDouble = 20.5 - 5.5;
            System.out.println("8. Subtraction (double): " + subDouble);

            // 9. Multiply two Byte variables
            byte b1 = 5, b2 = 10;
            int productByte = b1 * b2; // Multiplying bytes results in an int in Java
            System.out.println("9. Multiply Bytes: " + productByte);

            // 10. Divide two integers
            int divInt = b / a;
            System.out.println("10. Division (int): " + divInt);

            // 11. Remainder (Modulo)
            int remainder = 10 % 3;
            System.out.println("11. Remainder: " + remainder);

            // 12. Float variable
            float f1 = 10.5f;
            System.out.println("12. Float: " + f1);

            // 13. Two double variables
            double x = 1.1, y = 2.2;
            System.out.println("13. Doubles: " + x + " and " + y);

            // 14. Boolean assignment
            boolean status = true;
            System.out.println("14. Initial Boolean: " + status);

            // 15. Change boolean value
            status = false;
            System.out.println("15. Changed Boolean: " + status);

            // 16. Add integer and double
            double mixedSum = a + d1;
            System.out.println("16. Int + Double: " + mixedSum);

            // 17. Multiply double and integer
            double mixedProd = d1 * a;
            System.out.println("17. Double * Int: " + mixedProd);

            // 18. Sum of three integers
            int totalSum = a + b + c;
            System.out.println("18. Sum of three: " + totalSum);

            // 19. Average of three numbers
            double avg = (10 + 20 + 30) / 3.0;
            System.out.println("19. Average: " + avg);
        }
    }
