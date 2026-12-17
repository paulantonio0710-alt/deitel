public class PixelQuantization{
  public static void main(String[] args){
    int[] pixels = new int[250];
    int pixelColor = 10;
    for(int count = 0; count < pixels.length; count++){
      pixels[count] = pixelColor;
      if(count % 20 == 0 && count <= 180){
        if(count > 0){
          pixelColor += 20;
        }
      }
    }
    for(int number = 0; number < pixels.length; number++){
      System.out.printf("%d = %d  ",number, pixels[number] );
    }
  }
}

