/*
 * RemoveEveryOther - Creates a string with every other character
 */
import java.util.Scanner;

public class RemoveEveryOther
{
  public static void main(String[] args)
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a String: ");
    String input = sc.nextLine();
    
    String result = "";
    
    for (int i = 0; i < input.length(); i += 2) 
    {
      result += input.substring(i, i+1);
    }
    
    System.out.println("Every other character: " + result);
  }
}
