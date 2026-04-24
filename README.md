# Vehicle Hub 🚗🏍️

A Java-based demonstration of Object-Oriented Programming (OOP) principles, specifically focusing on **Inheritance**, **Encapsulation**, and **Method Overriding**. This project provides a base structure for managing different types of vehicles, such as cars and bikes, within a unified system.

## 🌟 Key Features

- **Base Class Implementation**: A core `Vehicle` class that handles shared attributes like `make`, `model`, and `year`.
- **Inheritance**: Subclasses (`Car` and `Bike`) inherit properties and behaviors from the parent class while adding their own unique features.
- **Polymorphism & Overriding**: The `describe()` method is overridden in subclasses to provide specific details relevant to the vehicle type.
- **Encapsulation**: All class fields are private, with access managed through getter and setter methods.

## 🏗️ Project Structure

The project consists of four main classes:

1.  **`Vehicle.java`**: The parent class containing common fields and methods like `start()` and `describe()`.
2.  **`Car.java`**: A subclass of `Vehicle` that adds a `numberOfDoors` attribute and a `honk()` action.
3.  **`Bike.java`**: A subclass of `Vehicle` that adds a `type` attribute (e.g., Mountain, Cruiser) and a `ringBell()` action.
4.  **`Main.java`**: The entry point of the application used to instantiate and demonstrate the vehicle objects.

## 🚀 Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or higher.
- A terminal or your favorite Java IDE (IntelliJ IDEA, Eclipse, VS Code).

### Installation & Execution
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/moradhi/vehicle-hub.git]

2. **Navigate to the project directory:**
   ```bash
   cd vehicle-hub

3. **Compile the source files:**
   ```bash
   javac *.java

4. **Run the program:**
   ```bash
   java Main

## Example Output
  ```bash
Car Details:
Year: 2020, Make: Toyota, Model: Camry
Number of Doors: 4

Bike Details:
Year: 2019, Make: Harley-Davidson, Model: Street 750
Bike Type: Cruiser

Car Actions:
Engine has started.
The car is honking.

Bike Actions:
Engine has started.
Bike bell is ringing!
```
## 🛠️ Usage Example
  ```bash
public class Truck extends Vehicle {
    private double payloadCapacity;

    public Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }

    @Override
    public void describe() {
        super.describe();
        System.out.println("Payload Capacity: " + payloadCapacity + " tons");
    }
}
