package ex;

public class ElectricCar extends Automobile {
	private double remainingCharge;

	public ElectricCar() {
		super();
		this.remainingCharge = 100.0;
	}

	public ElectricCar(String name, String model, double price, double distanceTraveled, double remainingCharge) {
		super(name, model, price, distanceTraveled);
		this.remainingCharge = remainingCharge;
	}

	public double calculateRemainingDistance() {
		return remainingCharge / 100.0;
	}

	public void printFullInfo() {
		System.out.println("Виробник: " + name);
		System.out.println("Модель: " + model);
		System.out.println("Ціна: " + price);
		System.out.println("Пройдено від останньої зарядки: " + distanceTraveled + " км");
		System.out.println("Залишок заряду: " + remainingCharge + "%");
		System.out.printf("Можна ще проїхати: %.2f км\n\n", calculateRemainingDistance());
	}
}