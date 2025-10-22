/*
 * Anagram - Checks if two strings are anagrams of each other
 * This program meets Activity 5 requirements:
 * - Has a main method
 * - Creates at least one new method called from main that takes at least one parameter
 * - Calls at least two distinct methods in the String class
 * - Uses conditional statements or compound Boolean expressions
 * - Uses iteration
 */
import java.util.Scanner;

public class Anagram
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    
    System.out.println("=== Anagram Checker ===");
    System.out.println("Enter two words to check if they are anagrams:");
    
    System.out.print("First word: ");
    String word1 = sc.nextLine();
    
    System.out.print("Second word: ");
    String word2 = sc.nextLine();
    
    // Call our custom method that takes parameters
    boolean areAnagrams = checkAnagram(word1, word2);
    
    if (areAnagrams) {
      System.out.println("\"" + word1 + "\" and \"" + word2 + "\" are anagrams!");
    } else {
      System.out.println("\"" + word1 + "\" and \"" + word2 + "\" are NOT anagrams.");
    }
    
    // Additional demonstration
    System.out.println("\n=== Additional Examples ===");
    demonstrateAnagrams();
  }
  
  /**
   * Checks if two strings are anagrams of each other
   * @param str1 the first string
   * @param str2 the second string
   * @return true if the strings are anagrams, false otherwise
   */
  public static boolean checkAnagram(String str1, String str2)
  {
    // Use String class methods: toLowerCase() and replaceAll()
    String cleanStr1 = str1.toLowerCase().replaceAll("[^a-z]", "");
    String cleanStr2 = str2.toLowerCase().replaceAll("[^a-z]", "");
    
    // Check if lengths are different (compound Boolean expression)
    if (cleanStr1.length() != cleanStr2.length()) {
      return false;
    }
    
    // Count characters in first string using iteration
    int[] charCount = new int[26];
    for (int i = 0; i < cleanStr1.length(); i++) {
      char c = cleanStr1.charAt(i);
      charCount[c - 'a']++;
    }
    
    // Subtract characters from second string using iteration
    for (int i = 0; i < cleanStr2.length(); i++) {
      char c = cleanStr2.charAt(i);
      charCount[c - 'a']--;
    }
    
    // Check if all counts are zero using iteration and conditional
    for (int count : charCount) {
      if (count != 0) {
        return false;
      }
    }
    
    return true;
  }
  
  /**
   * Demonstrates the anagram checker with some examples
   */
  public static void demonstrateAnagrams()
  {
    String[][] examples = {
      {"listen", "silent"},
      {"evil", "vile"},
      {"debit card", "bad credit"},
      {"astronomer", "moon starer"},
      {"hello", "world"}
    };
    
    for (String[] pair : examples) {
      boolean result = checkAnagram(pair[0], pair[1]);
      System.out.println(pair[0] + " & " + pair[1] + ": " + 
                        (result ? "Anagrams" : "Not anagrams"));
    }
  }
}
