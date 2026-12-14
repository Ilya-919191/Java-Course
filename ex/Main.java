package ex;

public class Main {
  public static void main(String[] args) {
    ElectricCar defaultElCar = new ElectricCar(); // Викликаний дефолтний конструктор ElectricCar та створення обєкта
    defaultElCar.printFullInfo(); // виклик меттоду

    ElectricCar tesla = new ElectricCar("Tesla", "Model 3", 42000, 175, 65.0); // Виклик конструктора із параметрами ElectricCar
    tesla.printFullInfo();

    Pickup ford = new Pickup("Ford", "Ranger", 38500, 240, 1100); // Конструктор з параметрами для Pickup
    ford.printFullInfo();
  }
}