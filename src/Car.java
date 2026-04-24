public class Car extends Vehicle {
  private int numberOfDoors;

  public Car(String make, String model, int year, int numberOfDoors) {
    super(make, model, year);
    this.numberOfDoors = numberOfDoors;
  }
  
  @Override
  public void describe() {
    super.describe();
    System.out.println("Number of Doors: " + numberOfDoors);
  }

  public void honk() {
    System.out.println("The car is honking.");
  }

  public int getNumberOfDoors() {
    return numberOfDoors;
  }
  public void setNumberOfDoors(int numberOfDoors) {
    this.numberOfDoors = numberOfDoors;
  }
}