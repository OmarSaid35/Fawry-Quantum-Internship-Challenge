//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Car gasCar = CarFactory.createCar("gas");
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.stop();

        System.out.println();

        Car electricCar = CarFactory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.stop();

        System.out.println();

        Car hybridCar = CarFactory.createCar("hybrid");
        hybridCar.start();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.stop();

        System.out.println();

        hybridCar.replaceEngine(new GasolineEngine());
        hybridCar.start();
        hybridCar.accelerate();

    }
}