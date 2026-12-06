import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task2Java {
    private static final Pattern WORD_PATTERN = Pattern.compile("[\\p{L}\\p{N}]+");

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String sentence = scanner.nextLine();

            while (true) {
                System.out.println();
                System.out.println("Sentence Tools");
                System.out.println("1. Count words");
                System.out.println("2. Count characters");
                System.out.println("3. Count vowels");
                System.out.println("4. Reverse the sentence");
                System.out.println("5. Check whether a word is a palindrome");
                System.out.println("6. Find the longest word");
                System.out.println("0. Quit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        System.out.println("Word count: " + countWords(sentence));
                        break;
                    case "2":
                        System.out.println("Character count (including spaces): "
                                + sentence.codePointCount(0, sentence.length()));
                        break;
                    case "3":
                        System.out.println("Vowel count: " + countVowels(sentence));
                        break;
                    case "4":
                        System.out.println("Reversed sentence: "
                                + new StringBuilder(sentence).reverse());
                        break;
                    case "5":
                        System.out.print("Enter a word: ");
                        String word = scanner.nextLine();
                        if (isPalindrome(word)) {
                            System.out.println("That is a palindrome.");
                        } else {
                            System.out.println("That is not a palindrome.");
                        }
                        break;
                    case "6":
                        String longestWord = findLongestWord(sentence);
                        if (longestWord.isEmpty()) {
                            System.out.println("No words were found.");
                        } else {
                            System.out.println("Longest word: " + longestWord);
                        }
                        break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Please choose a valid menu option.");
                }
            }
        }
    }

    private static int countWords(String text) {
        Matcher matcher = WORD_PATTERN.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    private static int countVowels(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char character = Character.toLowerCase(text.charAt(i));
            if (character == 'a' || character == 'e' || character == 'i'
                    || character == 'o' || character == 'u') {
                count++;
            }
        }
        return count;
    }

    private static boolean isPalindrome(String text) {
        String normalized = text.replaceAll("[^\\p{L}\\p{N}]", "")
                .toLowerCase(Locale.ROOT);
        return !normalized.isEmpty()
                && normalized.contentEquals(new StringBuilder(normalized).reverse());
    }

    private static String findLongestWord(String text) {
        Matcher matcher = WORD_PATTERN.matcher(text);
        String longestWord = "";
        int longestLength = 0;
        while (matcher.find()) {
            String word = matcher.group();
            int wordLength = word.codePointCount(0, word.length());
            if (wordLength > longestLength) {
                longestWord = word;
                longestLength = wordLength;
            }
        }
        return longestWord;
    }
}
