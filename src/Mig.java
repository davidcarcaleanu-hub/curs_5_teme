public class Mig extends AvioaneLupta {
    public Mig(String planeID, int totalEnginePower) {
        super(planeID, totalEnginePower);
    }

    public void highSpeedGeometry() {
        System.out.println(planeID + " - High speed geometry selected");
    }

    public void normalGeometry() {
        System.out.println(planeID + " - Normal geometry selected");
    }

}
