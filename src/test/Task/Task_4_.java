package Task;

public class Task_4_ {

    public static void arithmetic_Operator() {
        // Arithmetic Operator
        // 1. Addition
        int a = 10, b = 5;
        System.out.println("Sum = " + (a + b));

        // 2. Difference
        float x = 10.5f, y = 4.5f;
        System.out.println("Difference = " + (x - y));

        // 3. Multiplication
        int m = 2, n = 3, p = 4;
        System.out.println("Product = " + (m * n * p));

        // 4. Division & remainder
        int d1 = 10, d2 = 3;
        System.out.println("Quotient = " + (d1 / d2));
        System.out.println("Remainder = " + (d1 % d2));

        // 5. Modulus
        System.out.println("Remainder = " + (15 % 4));

        // 6. All operations
        int num1 = 8, num2 = 2;
        System.out.println("Add = " + (num1 + num2));
        System.out.println("Sub = " + (num1 - num2));
        System.out.println("Mul = " + (num1 * num2));
        System.out.println("Div = " + (num1 / num2));

        // 7. Average
        int sum = 10 + 20 + 30 + 40 + 50;
        System.out.println("Average = " + (sum / 5));

        // 8. Increment
        int i = 5;
        System.out.println("Before: " + i);
        System.out.println("After: " + (++i));

        // 9. Decrement
        int j = 5;
        System.out.println("Before: " + j);
        System.out.println("After: " + (--j));

        // 10. Area of rectangle
        int length = 10, width = 5;
        System.out.println("Area = " + (length * width));


    }

    public static void assignment_Operator() {
        //
        // 1. Simple assignment
        int r = 10;
        System.out.println(r);

        // 2. +=
        r += 5;
        System.out.println(r);

        // 3. -=
        r -= 3;
        System.out.println(r);

        // 4. *=
        r *= 2;
        System.out.println(r);

        // 5. /=
        r /= 2;
        System.out.println(r);

        // 6. %=
        r %= 3;
        System.out.println(r);

        // 7. Multiple updates
        int d = 10;
        d += 5;
        d *= 2;
        d -= 3;
        System.out.println(d);

        // 8. Swap without third variable
        int p = 5, q = 10;
        p = p + q;
        q = p - q;
        p = p - q;
        System.out.println("p=" + p + ", q=" + q);

        // 9. Apply all
        int t = 20;
        t += 10;
        t -= 5;
        t *= 2;
        t /= 5;
        t %= 3;
        System.out.println(t);

        // 10. Calculator style
        int result = 10;
        result += 5;
        result *= 2;
        System.out.println(result);
    }

    public static void logical_Operator() {

    // 1. Between 10 and 50
        int num = 25;
        System.out.println(num > 10 && num < 50);

    // 2. Divisible by 2 or 5
        System.out.println(num % 2 == 0 || num % 5 == 0);

    // 3. NOT
        boolean flag = true;
        System.out.println(!flag);

    // 4. Pass condition
        int marks = 50, attendance = 80;
        System.out.println(marks >= 40 && attendance >= 75);

    // 5. Login
        String user = "admin", pass = "1234";
        System.out.println(user.equals("admin") && pass.equals("1234"));

    // 6. Even and >100
        int n = 120;
        System.out.println(n % 2 == 0 && n > 100);

    // 7. Negative or odd
        int x = -3;
        System.out.println(x < 0 || x % 2 != 0);

    // 8. Leap year
        int year = 2024;
        System.out.println((year % 4 == 0 && year % 100 != 0) || year % 400 == 0);

    // 9. Age eligibility
        int age = 25;
        System.out.println(age >= 18 && age <= 60);

    // 10. Combined condition
        int a = 30;
        System.out.println(!(a < 10) && (a > 20 || a == 30));
    }
    public static void relational_Operator(){

    }
    public static void main(String[] args) {
        assignment_Operator();
        arithmetic_Operator();
        logical_Operator();
    }
}
