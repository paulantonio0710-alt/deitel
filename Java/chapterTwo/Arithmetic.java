import java.util.Scanner;
public class Arithmetic{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first Integer: ");
    int numOne = input.nextInt();
    System.out.print("Enter second Integer: ");
    int numTwo = input.nextInt();
    System.out.printf("%d squared is %d and %d squared is %d.%n", numOne, numOne * numOne, numTwo, numTwo * numTwo);
    System.out.printf("The sum of the squares of %d and %d is %d.%n", numOne, numTwo, numOne * numOne + numTwo * numTwo);
    System.out.printf("The difference between the squares of %d and %d is %d.%n", numOne, numTwo, numOne * numOne - numTwo * numTwo);
  }
}
