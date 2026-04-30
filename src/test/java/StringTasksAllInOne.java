
import java.util.*;

public class StringTasksAllInOne {

    public static void main(String[] args) {

        String str = "  Hello Java World  ";
        String str2 = "hello java world";

        // ===============================
        // 🟢 Beginner Level
        // ===============================

        System.out.println("Length: " + str.length());

        System.out.println("Uppercase: " + str.toUpperCase());

        System.out.println("Lowercase: " + str.toLowerCase());

        System.out.println("Trim: " + str.trim());

        String empty = "";
        System.out.println("Is Empty: " + empty.isEmpty());

        System.out.println("Concatenate: " + str.concat("!!!"));

        System.out.print("Characters: ");
        for (char c : str.toCharArray()) {
            System.out.print(c + " ");
        }
        System.out.println();

        // ===============================
        // 🟡 Intermediate Level
        // ===============================

        // Reverse
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("Reversed: " + reversed);

        // Palindrome
        String pal = "madam";
        String revPal = new StringBuilder(pal).reverse().toString();
        System.out.println("Palindrome: " + pal.equals(revPal));

        // Vowels & Consonants
        int vowels = 0, consonants = 0;
        String lower = str.toLowerCase();
        for (char c : lower.toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiou".indexOf(c) != -1) vowels++;
                else consonants++;
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        // Remove spaces
        System.out.println("No Spaces: " + str.replace(" ", ""));

        // Replace characters
        System.out.println("Replace: " + str.replace('a', '@'));

        // Substring
        System.out.println("Substring: " + str.substring(2, 7));

        // Starts/Ends
        System.out.println("Starts with 'He': " + str.trim().startsWith("He"));
        System.out.println("Ends with 'ld': " + str.trim().endsWith("ld"));

        // Compare
        System.out.println("Equals: " + str.equals(str2));
        System.out.println("EqualsIgnoreCase: " + str.equalsIgnoreCase(str2));
        System.out.println("CompareTo: " + str.compareTo(str2));

        // ===============================
        // 🟠 Advanced Level
        // ===============================

        String sentence = "Java is fun to learn";

        // Word count
        System.out.println("Word Count: " + sentence.split(" ").length);

        // Duplicate characters
        Set<Character> set = new HashSet<>();
        System.out.print("Duplicates: ");
        for (char c : str.toCharArray()) {
            if (!set.add(c)) System.out.print(c + " ");
        }
        System.out.println();

        // First non-repeated
        for (char c : str.toCharArray()) {
            if (str.indexOf(c) == str.lastIndexOf(c)) {
                System.out.println("First Non-Repeated: " + c);
                break;
            }
        }

        // Remove duplicates
        StringBuilder noDup = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (noDup.indexOf(String.valueOf(c)) == -1) {
                noDup.append(c);
            }
        }
        System.out.println("No Duplicates: " + noDup);

//        // Anagram
//        String a = "listen", b = "silent";
//        char[] arr1 = a.toCharArray();
//        char[] arr2 = b.toCharArray();
//        Arrays.sort(arr1);
//        Arrays.sort(arr2);
//        System.out.println("Anagram: " + Arrays.equals(arr1, arr2));

        // Compression
        String comp = "aaabbc";
        StringBuilder compressed = new StringBuilder();
        int count = 1;
        for (int i = 0; i < comp.length(); i++) {
            if (i < comp.length() - 1 && comp.charAt(i) == comp.charAt(i + 1)) {
                count++;
            } else {
                compressed.append(comp.charAt(i)).append(count);
                count = 1;
            }
        }
        System.out.println("Compressed: " + compressed);

        // Extract digits
        String mix = "abc123xyz";
        System.out.println("Digits: " + mix.replaceAll("\\D", ""));

        // Frequency
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : str.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println("Frequency: " + freq);

        // ===============================
        // 🔴 Expert Level
        // ===============================

        // Longest word
        String longest = "";
        for (String word : sentence.split(" ")) {
            if (word.length() > longest.length()) longest = word;
        }
        System.out.println("Longest Word: " + longest);

        // Reverse each word
        System.out.print("Reverse Each Word: ");
        for (String word : sentence.split(" ")) {
            System.out.print(new StringBuilder(word).reverse() + " ");
        }
        System.out.println();

        // Rotation
        String s1 = "ABCD", s2 = "CDAB";
        System.out.println("Rotation: " + (s1.length() == s2.length() && (s1 + s1).contains(s2)));

        // Remove special characters
        String special = "a@b#c$123";
        System.out.println("No Special: " + special.replaceAll("[^a-zA-Z0-9]", ""));

        // Email validation
        String email = "test@gmail.com";
        System.out.println("Valid Email: " + email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$"));

        // Count types
        int upper = 0, lowerCount = 0, digits = 0, specialCount = 0;
        for (char c : special.toCharArray()) {
            if (Character.isUpperCase(c)) upper++;
            else if (Character.isLowerCase(c)) lowerCount++;
            else if (Character.isDigit(c)) digits++;
            else specialCount++;
        }
        System.out.println("Upper: " + upper + ", Lower: " + lowerCount + ", Digits: " + digits + ", Special: " + specialCount);

        // Second most frequent character
        List<Map.Entry<Character, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((x, y) -> y.getValue() - x.getValue());
        if (list.size() > 1) {
            System.out.println("Second Most Frequent: " + list.get(1).getKey());
        }

    }
}
