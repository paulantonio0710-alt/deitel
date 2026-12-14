import java.util.Scanner;
public class ComparingIntegers{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter number: ");
    int number = input.nextInt();
    int numSquared = number * number;
    if(number > 100){
      System.out.println(number + " > 100.");
    }
    if(numSquared > 100){
      System.out.println(numSquared + " > 100.");
    }
    if(number < 100){
      System.out.println(number + " < 100.");
    }
    if(numSquared < 100){
      System.out.println(numSquared + " < 100.");
    }
    if(number == 100){
      System.out.println(number + " == 100.");
    }
    if(numSquared == 100){
      System.out.println(numSquared + " == 100.");
    }
    if(number != 100){
      System.out.println(number + " != 100.");
    }
    if(numSquared != 100){
      System.out.println(numSquared + " != 100.");
    }
  }
}
