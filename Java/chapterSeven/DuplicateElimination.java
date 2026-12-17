import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;
public class DuplicateElimination{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int[] array = new int[10];
    ArrayList<Integer> newArray = new ArrayList<>();
    Arrays.fill(array, -1);
    for(int count = 0; count < array.length; count++){
      System.out.print("Enter number: ");
      int number = input.nextInt();
      while(number < 10 || number > 100){
        System.out.println("Invalid input!");
        System.out.print("Enter number: ");
        number = input.nextInt();
      }
      array[count] = number;
      
    }
    for(int index = 0; index < array.length; index++){
      if(newArray.contains(array[index])){
        continue;
      }
      newArray.add(array[index]);
    }
    System.out.println(newArray.toString());
  }
}
