/*
 * Dyslexia - Replaces d, b, p, q with random d, b, p, q
 */
import java.util.Scanner;

public class Dyslexia
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String: ");
    String input = sc.nextLine();
    
    String result = "";
    String[] replacements = {"d", "b", "p", "q"};
    
    for (int i = 0; i < input.length(); i++) 
    {
      String currentChar = input.substring(i, i+1).toLowerCase();
      if (currentChar.equals("d") || currentChar.equals("b") || 
          currentChar.equals("p") || currentChar.equals("q"))
      {
        int randomIndex = (int)(Math.random() * 4);
        result += replacements[randomIndex];
      }
      else
      {
        result += input.substring(i, i+1);
      }
    }
    
    System.out.println("Dyslexia simulation: " + result);
  }
}
