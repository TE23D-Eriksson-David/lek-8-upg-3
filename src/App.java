import vehicles.*;

public class App {
    public static void main(String[] args) throws Exception {
        Fleet fleet = new Fleet();
        Car Bubblan = new Car("SK 803", 1934, 200);
        Bus VW = new Bus("T1", 1950);

        fleet.addVehicle(Bubblan);
        fleet.addVehicle(VW);

        fleet.drawAll();
        fleet.printInfo();
        fleet.driveAll();
        fleet.pickUpAll(10);

        for (int i = 0; i < fleet.get_numberOfVehicles(); i++) {
            Vehicle V = fleet.get_Vehicle(i);
            if (V instanceof Car) {
                ((Car)V).revEngine();
            }
        }

    }
}
