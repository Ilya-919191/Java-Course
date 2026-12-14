package ex;

public class Pickup extends Automobile {
  private double payloadCapacity;

  public Pickup() {
    super();
    this.payloadCapacity = 1000.0;
  }

  public Pickup(String name, String model, double price, double distanceTraveled, double payloadCapacity) {
    super(name, model, price, distanceTraveled);
    this.payloadCapacity = payloadCapacity;
  }

  public void printFullInfo() {
    System.out.println("Виробник: " + name);
    System.out.println("Модель: " + model);
    System.out.println("Ціна: " + price);
    System.out.println("Пройдено від останньої заправки: " + distanceTraveled + " км");
    System.out.println("Вантажопідйомність: " + payloadCapacity + " кг\n\n");
  }
}