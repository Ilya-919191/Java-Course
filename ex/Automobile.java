package ex;

public class Automobile {
  protected String name; // Поля класу Automobile
  protected String model;
  protected double price;
  protected double distanceTraveled;

  // Конструктор за замовченням
  public Automobile() {
    this.name = "Невідомо";
    this.model = "Базова модель";
  }

  // Конструктор з параметрами
  public Automobile(String name, String model, double price, double distanceTraveled) {
    this.name = name;
    this.model = model;
    this.price = price;
    this.distanceTraveled = distanceTraveled;
  }
}