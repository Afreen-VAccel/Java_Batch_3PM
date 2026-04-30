public class StringMethodsDemo {
    public static void main(String[] args) {
       /*
        String str = "  Hello Java World  ";
        String str2 = "hello java world";

        // 1. length()
        System.out.println("Length: " + str.length());
        System.out.println("Length :" + str2.length());
        // 2. Trim- remove space from starting and ending
        System.out.println("Trim: '" + str.trim() + "'");
        System.out.println("Trim: " + str.trim());
        // 3. toUpperCase()
        System.out.println("Uppercase: " + str.toUpperCase());
        // 4. toLowerCase()
        System.out.println("Lowercase: " + str.toLowerCase());
        // 5. charAt()
        System.out.println("Character at index 2: " + str.charAt(2));
        // 6. indexOf()
        System.out.println("Index of 'a': " + str.indexOf("a"));
        // 7. lastIndexOf()
        System.out.println("Last index of 'o': " + str.lastIndexOf("a"));
        // 8. contains()
        System.out.println("Contains 'Java': " + str.contains("java"));*/
        String str = "Hello Java World";
        String str2 = "hello java world";
        // 9. equals()
        System.out.println("Equals: " + str.equals(str2));
        // 10. equalsIgnoreCase()
        System.out.println("Equals Ignore Case: " + str.trim().equalsIgnoreCase(str2));
        // 11. substring()
        System.out.println("Substring (0-5): " + str2.substring(0, 5));
        // 12. replace()
        System.out.println("Replace: " + str.replace("Java", "Selenium"));
        // 13. startsWith()
        System.out.println("Starts with '  He': " + str.startsWith("  He"));
        // 14. endsWith()
        System.out.println("Ends with 'ld  ': " + str.endsWith("ld  "));
        // 15. isEmpty()
        String emptyStr = "";
        System.out.println("Is Empty: " + emptyStr.isEmpty());
        // 16. concat()
        System.out.println("Concat: " + str.concat("!!!"));
        // 17. split()
        String sentence = "Java is fun to learn";
        String[] words = str.split(" ");
        System.out.println("Split words:");
        for (String word : words) {
            System.out.println(word);
        }
        // 18. join()
        String joined =str.join("-", "Java", "Selenium", "TestNG");
        System.out.println("Joined: " + joined);
        // 19. valueOf()
        int num = 100;
        String numStr = String.valueOf(num);
        System.out.println("ValueOf: " + numStr);
        // 20. compareTo()
        System.out.println("CompareTo: " + "Apple".compareTo("Banana"));
        // 21. toCharArray()
        char[] chars = str.toCharArray();
        System.out.println("Characters:");
        for (char c : chars) {
            System.out.print(c + " ");
        }
        // 22. matches() (regex)
        String email = "test@gmail.com";
        System.out.println("\nValid Email: " + email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$"));


    }
}