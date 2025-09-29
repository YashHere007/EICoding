package creational.factory;

public class FactoryDemo {
    public static void main(String[] args) {
        Vehicle car = VehicleFactory.getVehicle("car");
        car.manufacture();

        Vehicle bike = VehicleFactory.getVehicle("bike");
        bike.manufacture();
    }
}
