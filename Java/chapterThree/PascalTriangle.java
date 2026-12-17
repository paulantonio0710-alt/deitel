public class PascalTriangle{
  public static void main(String[] args){
    for(int rows = 1; rows <= 8; rows++){
      for(int spaces = 8; spaces >= rows; spaces--){
          System.out.print(" ");
      }
      int storeNumber= 1;
      for(int columns = 1; columns <= rows; columns++){
        System.out.print(storeNumber + " ");
        storeNumber = storeNumber * (rows - columns)/columns; 
      }
      System.out.println();
    }
  }
}
