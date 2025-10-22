import java.util.Scanner;
import java.io.File;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Class that contains helper methods for the Review Lab
 **/
public class Review {
  
  private static HashMap<String, Double> sentiment = new HashMap<String, Double>();
  private static ArrayList<String> posAdjectives = new ArrayList<String>();
  private static ArrayList<String> negAdjectives = new ArrayList<String>();
  
  static{
    try {
      Scanner input = new Scanner(new File("cleanSentiment.csv"));
      while(input.hasNextLine()){
        String[] temp = input.nextLine().split(",");
        sentiment.put(temp[0],Double.parseDouble(temp[1]));
        // System.out.println("added "+ temp[0]+", "+temp[1]);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing cleanSentiment.csv");
    }
  
  
  //read in the positive adjectives in postiveAdjectives.txt
     try {
      Scanner input = new Scanner(new File("positiveAdjectives.txt"));
      while(input.hasNextLine()){
        String line = input.nextLine().trim();
        String adjective = line.split(",")[0]; // Extract just the adjective part
        posAdjectives.add(adjective);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing postitiveAdjectives.txt\n" + e);
    }   

  //read in the negative adjectives in negativeAdjectives.txt
     try {
      Scanner input = new Scanner(new File("negativeAdjectives.txt"));
      while(input.hasNextLine()){
        String line = input.nextLine().trim();
        String adjective = line.split(",")[0]; // Extract just the adjective part
        negAdjectives.add(adjective);
      }
      input.close();
    }
    catch(Exception e){
      System.out.println("Error reading or parsing negativeAdjectives.txt");
    }
  }
  
  /** 
   * returns a string containing all of the text in fileName (including punctuation), 
   * with words separated by a single space 
   */
  public static String textToString( String fileName )
  {  
    String temp = "";
    try {
      Scanner input = new Scanner(new File(fileName));
      
      //add 'words' in the file to the string, separated by a single space
      while(input.hasNext()){
        temp = temp + input.next() + " ";
      }
      input.close();
      
    }
    catch(Exception e){
      System.out.println("Unable to locate " + fileName);
    }
    // remove any additional space that may have been added at the end of the string
    return temp.trim();
  }
  
  /**
   * @returns the sentiment value of word as a number between -1 (very negative) to 1 (very positive sentiment) 
   */
  public static double sentimentVal( String word )
  {
    try
    {
      return sentiment.get(word.toLowerCase());
    }
    catch(Exception e)
    {
      return 0;
    }
  }
  
  /**
   * Returns the ending punctuation of a string, or the empty string if there is none 
   */
  public static String getPunctuation( String word )
  { 
    String punc = "";
    for(int i=word.length()-1; i >= 0; i--){
      if(!Character.isLetterOrDigit(word.charAt(i))){
        punc = punc + word.charAt(i);
      } else {
        return punc;
      }
    }
    return punc;
  }

      /**
   * Returns the word after removing any beginning or ending punctuation
   */
  public static String removePunctuation( String word )
  {
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(0)))
    {
      word = word.substring(1);
    }
    while(word.length() > 0 && !Character.isAlphabetic(word.charAt(word.length()-1)))
    {
      word = word.substring(0, word.length()-1);
    }
    
    return word;
  }
 
  /** 
   * Randomly picks a positive adjective from the positiveAdjectives.txt file and returns it.
   */
  public static String randomPositiveAdj()
  {
    int index = (int)(Math.random() * posAdjectives.size());
    return posAdjectives.get(index);
  }
  
  /** 
   * Randomly picks a negative adjective from the negativeAdjectives.txt file and returns it.
   */
  public static String randomNegativeAdj()
  {
    int index = (int)(Math.random() * negAdjectives.size());
    return negAdjectives.get(index);
    
  }
  
  /** 
   * Randomly picks a positive or negative adjective and returns it.
   */
  public static String randomAdjective()
  {
    boolean positive = Math.random() < .5;
    if(positive){
      return randomPositiveAdj();
    } else {
      return randomNegativeAdj();
    }
  }
  
  /**
   * Calculates the total sentiment value of a review
   * @param fileName the name of the review file
   * @return the total sentiment value
   */
  public static double totalSentiment(String fileName)
  {
    String review = textToString(fileName);
    String[] words = review.split(" ");
    double totalSentiment = 0.0;
    
    for (String word : words) {
      // Remove punctuation from the word
      String cleanWord = removePunctuation(word);
      if (!cleanWord.isEmpty()) {
        totalSentiment += sentimentVal(cleanWord);
      }
    }
    
    return totalSentiment;
  }
  
  /**
   * Converts a sentiment value to a star rating (1-5 stars)
   * @param sentiment the sentiment value
   * @return the star rating as a string
   */
  public static String starRating(double sentiment)
  {
    if (sentiment >= 2.0) {
      return "*****";
    } else if (sentiment >= 1.0) {
      return "****";
    } else if (sentiment >= 0.0) {
      return "***";
    } else if (sentiment >= -1.0) {
      return "**";
    } else {
      return "*";
    }
  }
  
  /**
   * Creates a fake review by replacing marked adjectives with random adjectives
   * @param fileName the name of the annotated review file
   * @return a fake review with replaced adjectives
   */
  public static String fakeReview(String fileName)
  {
    String review = textToString(fileName);
    String result = "";
    int i = 0;
    
    while (i < review.length()) {
      if (review.charAt(i) == '*') {
        // Find the end of the adjective (next space or punctuation)
        int start = i + 1; // Skip the asterisk
        int end = start;
        
        // Find the end of the word
        while (end < review.length() && Character.isLetter(review.charAt(end))) {
          end++;
        }
        
        // Replace with a random adjective
        String replacement = randomAdjective();
        result += replacement;
        
        // Move past the asterisk and adjective
        i = end;
      } else {
        result += review.charAt(i);
        i++;
      }
    }
    
    return result;
  }
}
