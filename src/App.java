public class App {
    public static void main(String[] args) {
        Avioane avion1 = new Boeing("Boeing 737 Max 8", 30000, 189);
        Avioane avion2 = new Concorde("Aérospatiale-BAC Concorde", 38000, 100);
        Avioane avion3 = new Mig("Mig21 Lancer", 22000);
        Avioane avion4 = new TomCat("F 14 TomCat", 74000);

        avion1.takeOff();
        avion1.fly();
        avion1.land();

        avion2.takeOff();
        avion2.fly();
        ((Concorde) avion2).goSuperSonic();
        avion2.land();

        avion3.takeOff();
        avion3.fly();
        ((Mig) avion3).highSpeedGeometry();
        avion3.land();

        avion4.takeOff();
        avion4.fly();
        avion4.land();

    }
}
