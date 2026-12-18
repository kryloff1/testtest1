package org.example;

public class Palindrome {
    public static void main(String[] args) {
        String[] names = {"level", "hello", "racecar", "world", "madam"};
        for (int i = 0; i < names.length; i++) {
            String word = names[i];
            boolean result = isPalindrome(word);
            System.out.println(word + " - " + (result ? " Палиндром;" : " Не палиндром; "));
        }
    }


    public static boolean isPalindrome(String word) {
        for (int i = 0; i < word.length() / 2; i++) {
            if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}












