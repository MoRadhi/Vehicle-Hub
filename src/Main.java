public class Main {
  public static void main(String[] args) {
    Car car = new Car("Toyota", "Camry", 2020, 4);
    Bike bike = new Bike("Harley-Davidson", "Street 750", 2019, "Cruiser");

    System.out.println("Car Details:");
    car.describe();
    System.out.println("\nBike Details:");
    bike.describe();

    System.out.println("\nCar Actions:");
    car.start();
    car.honk();

    System.out.println("\nBike Actions:");
    bike.start();
    bike.ringBell();
  }
}
