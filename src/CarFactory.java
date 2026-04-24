public class CarFactory {
    public static Car createCar(String type) {
        if (type.equalsIgnoreCase("gas")) {
            return new Car(new GasolineEngine());
        }

        if (type.equalsIgnoreCase("electric")) {
            return new Car(new ElectronicEngine());
        }

        if (type.equalsIgnoreCase("hybrid")) {
            return new Car(new MixedHybridEngine());
        }

        return null;
    }
}
//Used Factory Design Pattert here.
