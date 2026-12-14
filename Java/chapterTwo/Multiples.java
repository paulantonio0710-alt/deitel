import java.util.Scanner;
public class Multiples{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter first integer: ");
    int numOne = input.nextInt();
    System.out.print("Enter second integer: ");
    int numTwo = input.nextInt();
    int numOneTripled = numOne * numOne * numOne;
    int numTwoDoubled = numTwo * numTwo;
    double factor = (double)numOneTripled/numTwoDoubled;
    if(numOneTripled % numTwoDoubled == 0){
      System.out.printf("%d divided by %d is %d.%n", numOneTripled, numTwoDoubled, numOneTripled/numTwoDoubled);
    }
    else{
      System.out.printf("%d is not a multiple of %d, %d divided by %d is %.2f.%n", numOneTripled, numTwoDoubled, numOneTripled, numTwoDoubled, factor);
    }
  }
}
