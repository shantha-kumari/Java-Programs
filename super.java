class Vehicle {
    int vehicleNo;
    Vehicle(int vehicleNo) {
        this.vehicleNo = vehicleNo;
    }
    void display() {
        System.out.println("Vehicle Number: " + vehicleNo);
    }
}

class Car extends Vehicle {
    String fuelType;

    Car(int vehicleNo, String fuelType) {
        super(vehicleNo);
        this.fuelType = fuelType;
    }

    void display() {
        super.display();
        System.out.println("Fuel Type: " + fuelType);
    }
}
 class Super {
    public static void main(String[] args) {
        Car c = new Car(101, "Petrol");
        c.display();
    }
}