public class Vehicle {
    private String color;
    private int numberOfPassengers;
    private int cargoCapacity;
    private int fuelCapacity;
    private int speedMph;

    public Vehicle(String color) {
        this.color = color;
        System.out.println("This is a vehicle:");
    }

    public Vehicle(){
    }

    //region getters/setters
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }
    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public int getCargoCapacity() {
        return cargoCapacity;
    }
    public void setCargoCapacity(int cargoCapacity) {
        this.cargoCapacity = cargoCapacity;
    }

    public int getFuelCapacity() {
        return fuelCapacity;
    }
    public void setFuelCapacity(int fuelCapacity) {
        this.fuelCapacity = fuelCapacity;
    }

    public int getSpeedMph() {
        return speedMph;
    }
    public void setSpeedMph(int speedMph) {
        this.speedMph = speedMph;
    }


    //endregion

    //shared methods:
    //method fuelGas


    //different fields:
    //gas fill
    //insurance rate
    //roads
    //safety measure

    //different methods:
    //hauling
    //lane splitting
    //land/water/air mode
}
