package Task;

public class Task_1_ConcatenationTask {

        public static void main(String[] args) {
            // 1. "Hello" + "World" -> HelloWorld
            System.out.println("1. " + ("Hello" + "World"));

            // 2. "Java" + 17 -> Java17
            System.out.println("2. " + ("Java" + 17));

            // 3. 10 + 20 + " total" -> 30 total (Math occurs before string)
            System.out.println("3. " + (10 + 20 + " total"));

            // 4. "Total: " + 10 + 20 -> Total: 1020 (String turns numbers into strings)
            System.out.println("4. " + ("Total: " + 10 + 20));

            // 5. "Total: " + (10 + 20) -> Total: 30 (Parentheses force math first)
            System.out.println("5. " + ("Total: " + (10 + 20)));

            // 6. 5 + 5 + "5" -> 105
            System.out.println("6. " + (5 + 5 + "5"));

            // 7. "5" + 5 + 5 -> 555
            System.out.println("7. " + ("5" + 5 + 5));

            // 8. "Result: " + (10 > 5) -> Result: true
            System.out.println("8. " + ("Result: " + (10 > 5)));

            // 9. "" + 100 + 200 -> 100200
            System.out.println("9. " + ("" + 100 + 200));

            // 10. (10 / 2) + " items" -> 5 items
            System.out.println("10. " + ((10 / 2) + " items"));

            // 11. "Value: " + 5 * 2 -> Value: 10 (Multiplication has higher precedence)
            System.out.println("11. " + ("Value: " + 5 * 2));

            // 12. "A" + "B" + 1 + 2 -> AB12
            System.out.println("12. " + ("A" + "B" + 1 + 2));

            // 13. 1 + 2 + "A" + "B" -> 3AB
            System.out.println("13. " + (1 + 2 + "A" + "B"));

            // 14. "Score: " + (100 - 20) -> Score: 80
            System.out.println("14. " + ("Score: " + (100 - 20)));

            // 15. "Is " + 10 + 10 + " equal to 20?" -> Is 1010 equal to 20?
            System.out.println("15. " + ("Is " + 10 + 10 + " equal to 20?"));
        }
    }


