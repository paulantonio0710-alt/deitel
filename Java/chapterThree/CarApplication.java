public class CarApplication{
  public static void main(String[] args){
    Car porsche = new Car("911 Turbo S", "2017", 197_000);
    Car bentley = new Car("Bentyga EWB", "2021", 343_000);
    System.out.printf("Price of the Porsche %s %s model before discount is %.2f.%n", porsche.getModel(), porsche.getYear(), porsche.getPrice());
    System.out.printf("Price of the Bentley %s %s model before discount is %.2f.%n", bentley.getModel(), bentley.getYear(), bentley.getPrice());
    double porscheDiscount = porsche.getPrice() - (5.0/100 * porsche.getPrice());
    porsche.setPrice(porscheDiscount);
    double bentleyDiscount = bentley.getPrice() - (7.0/100 * bentley.getPrice());
    bentley.setPrice(bentleyDiscount);
    System.out.printf("Price of the Porsche %s %s model after a 5%% discount is %.2f.%n", porsche.getModel(), porsche.getYear(), porsche.getPrice());
    System.out.printf("Price of the Bentley %s %s model after a 7%% discount is %.2f.%n", bentley.getModel(), bentley.getYear(), bentley.getPrice());
  }
}
