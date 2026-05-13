public class StringPrograms {

    public static void main(String[] args) {

        String str = "madam";
        String sentence = "Java is easy to learn";
        String lower = "welcome";

        // 1. Reverse a String
        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse = reverse + str.charAt(i);
        }

        System.out.println("Original String : " + str);
        System.out.println("Reversed String : " + reverse);

        // 2. Check Palindrome
        if (str.equals(reverse)) {
            System.out.println(str + " is Palindrome");
        } else {
            System.out.println(str + " is Not Palindrome");
        }

        // 3. Count Vowels
        int vowelCount = 0;

        for (int i = 0; i < sentence.length(); i++) {

            char ch = sentence.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                    ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' ||
                    ch == 'O' || ch == 'U') {

                vowelCount++;
            }
        }

        System.out.println("Number of vowels : " + vowelCount);

        // 4. Count Words
        int wordCount = 1;

        for (int i = 0; i < sentence.length(); i++) {

            if (sentence.charAt(i) == ' ') {
                wordCount++;
            }
        }

        System.out.println("Number of words : " + wordCount);

        // 5. Convert Lowercase to Uppercase
        String upper = "";

        for (int i = 0; i < lower.length(); i++) {

            char ch = lower.charAt(i);

            if (ch >= 'a' && ch <= 'z') {

                ch = (char)(ch - 32);
            }

            upper = upper + ch;
        }

        System.out.println("Lowercase String : " + lower);
        System.out.println("Uppercase String : " + upper);
    }
}