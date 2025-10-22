/*
 * Activity 2.1.3
 */
import java.util.Scanner;

public class AtLeastOne
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String: ");
    String input = sc.nextLine();

    int count = 0;
    boolean hasPattern = false;

    for (int i = 0; i < input.length(); i++) 
    {
      if (input.substring(i,i+1).equals("b"))
      {
        count++;
        if (count == 2)
        {
          hasPattern = true;
        }
      }
      else
      {
        count = 0;
      }
    }
    
    if (hasPattern)
    {
      System.out.println("Your input contained two or more consecutive \"b\"s");
    }
    else 
    {
      System.out.println("Your input did not contain two or more consecutive \"b\"s");      
    }

  }
}