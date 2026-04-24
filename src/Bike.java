public class Bike extends Vehicle {
  private String type; // e.g., "Mountain", "Road", "Hybrid"
  
  public Bike(String make, String model, int year, String type) {
    super(make, model, year);
    this.type = type;
  }

  @Override
  public void describe() {
    super.describe();
    System.out.println("Bike Type: " + type);
  }

  public void ringBell() {
    System.out.println("Bike bell is ringing!");
  }

  public void getBikeType() {
    System.out.println("Bike Type: " + type);
  }
  public void setBikeType(String type) {
    this.type = type;
  }
} 
  
