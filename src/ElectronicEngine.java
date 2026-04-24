public class ElectronicEngine implements Engine {
    private int engineSpeed = 0;

    public void increase() {
        engineSpeed++;
    }

    public void decrease() {
        if (engineSpeed > 0) {
            engineSpeed--;
        }
    }

    public void syncSpeed(int carSpeed) {
        while (engineSpeed < carSpeed) {
            increase();
        }

        while (engineSpeed > carSpeed) {
            decrease();
        }
    }

    public String getType() {
        return "Electronic Engine";
    }
}
