import java.util.Scanner;
public class AreaOfCircle{
  public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    System.out.print("Enter radius: ");
    int radius = input.nextInt();
    System.out.printf("Radius = %d.%nDiameter = %d.%nCircumference = %.2f.%nArea = %.2f.%n", radius, radius * 2, 2 * Math.PI * radius, Math.PI * radius * radius);
  }
}
