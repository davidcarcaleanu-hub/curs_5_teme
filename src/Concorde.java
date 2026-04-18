public class Concorde extends AvioaneCalatori {
    public Concorde(String planeID, int totalEnginePower, int maxPassengers) {
        super(planeID, totalEnginePower, maxPassengers);
    }

    public void goSuperSonic() {
        System.out.println(planeID + " - Supersonic mode activated");
    }

    public void goSubSonic() {
        System.out.println(planeID + " - Supersnic mode deactivated");
    }

}
