public class MixedHybridEngine implements Engine{
    private GasolineEngine gasEngine;
    private ElectronicEngine electricEngine;

    public MixedHybridEngine() {
        gasEngine = new GasolineEngine();
        electricEngine = new ElectronicEngine();
    }

    public void increase() {
    }

    public void decrease() {
    }

    public void syncSpeed(int carSpeed) {
        if (carSpeed < 50) {
            electricEngine.syncSpeed(carSpeed);
            gasEngine.syncSpeed(0);
        } else {
            gasEngine.syncSpeed(carSpeed);
            electricEngine.syncSpeed(0);
        }
    }

    public String getType() {
        return "Mixed Hybrid Engine";
    }
}
