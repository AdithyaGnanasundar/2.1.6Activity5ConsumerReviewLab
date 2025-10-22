/*
 * HowMany - Counts occurrences of a character in a string
 */
import java.util.Scanner;

public class HowMany
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String: ");
    String input = sc.nextLine();
    
    System.out.println("Enter a character to count: ");
    String target = sc.nextLine();
    
    int count = 0;
    
    for (int i = 0; i < input.length(); i++) 
    {
      if (input.substring(i, i+1).equals(target))
      {
        count++;
      }
    }
    
    System.out.println("The character \"" + target + "\" appears " + count + " times in \"" + input + "\"");
  }
}
