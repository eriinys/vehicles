public class Main {
    public static void main(String[] args) {
        Moped slowRide = new Moped();
        Car regularCar = new Car("SUV", "Blue");
        SemiTruck truck = new SemiTruck();
        Hovercraft hovercraft = new Hovercraft();

        slowRide.setColor("red");
        System.out.println(slowRide.getColor());

        regularCar.setNumberOfPassengers(4);
        System.out.println(regularCar.getNumberOfPassengers());

        truck.setFuelCapacity(15);
        System.out.println(truck.getFuelCapacity());

        hovercraft.setSpeedMph(35);
        System.out.println(hovercraft.getSpeedMph());

    }
}
