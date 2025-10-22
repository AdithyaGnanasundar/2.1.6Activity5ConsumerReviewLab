/*
 * RemoveVowels - Removes all vowels from a string
 */
import java.util.Scanner;

public class RemoveVowels
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String: ");
    String input = sc.nextLine();
    
    String result = "";
    
    for (int i = 0; i < input.length(); i++) 
    {
      String currentChar = input.substring(i, i+1).toLowerCase();
      if (!currentChar.equals("a") && !currentChar.equals("e") && 
          !currentChar.equals("i") && !currentChar.equals("o") && 
          !currentChar.equals("u"))
      {
        result += input.substring(i, i+1);
      }
    }
    
    System.out.println("String without vowels: " + result);
  }
}
