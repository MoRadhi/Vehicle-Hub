public class Vehicle {
  private String make;
  private String model;
  private int year;

  public Vehicle(String make, String model, int year) {
    this.make = make;
    this.model = model;
    this.year = year;
  }

  public void describe() {
    System.out.println("Year: " + year + ", Make: " + make + ", Model: " + model);
  }
  public void start() {
    System.out.println("Engine has started.");
  }
  
  public String getMake() {
    return make;
  }
  public String getModel() {
    return model;
  }
  public int getYear() {
    return year;
  }
  public void setMake(String make) {
    this.make = make;
  }
  public void setModel(String model) {
    this.model = model;
  }
  public void setYear(int year) {
    this.year = year;
  }
}