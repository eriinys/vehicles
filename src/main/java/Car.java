public class Car extends  Vehicle {
    private String carType;

    public Car(String carType, String color){
        super(color);
        this.carType = carType;
        System.out.println("Car type: " + carType + "\nCar color: " + color);
    }
}
