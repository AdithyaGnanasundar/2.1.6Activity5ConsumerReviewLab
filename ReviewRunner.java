class ReviewRunner {
  public static void main(String[] args) 
  {
    /* Test the fakeReview method */
    System.out.println("Original review:");
    System.out.println(Review.textToString("SimpleReview.txt"));
    System.out.println();
    
    System.out.println("Fake review:");
    System.out.println(Review.fakeReview("SimpleReview.txt"));
    System.out.println();
    
    System.out.println("Another fake review:");
    System.out.println(Review.fakeReview("SimpleReview.txt"));
  }
}