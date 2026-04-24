public class Car {
    private Engine engine;
    private int speed;

    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
    }

    public void replaceEngine(Engine newEngine) {
        engine = newEngine;
        engine.syncSpeed(speed);
        System.out.println("Engine replaced with " + engine.getType());
    }

    public void start() {
        speed = 0;
        engine.syncSpeed(speed);
        System.out.println("Car started using " + engine.getType());
    }

    public void stop() {
        while (speed > 0) {
            brake();
        }
        System.out.println("Car stopped");
    }

    public void accelerate() {
        if (speed < 200) {
            speed += 20;
            if (speed > 200) {
                speed = 200;
            }

            engine.syncSpeed(speed);
            System.out.println("Speed: " + speed);
        }
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            if (speed < 0) {
                speed = 0;
            }

            engine.syncSpeed(speed);
            System.out.println("Speed: " + speed);
        }
    }
}
