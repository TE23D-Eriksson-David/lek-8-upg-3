package vehicles;
import java.util.ArrayList;

public class Fleet {
int AntalVehicles;
ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();



public void addVehicle(Vehicle v){
    vehicles.add(v);
    AntalVehicles++;
}

public void drawAll(){
    for (Vehicle vehicle : vehicles) {
        vehicle.draw();
    }
}

public void driveAll(){
    for (Vehicle vehicle : vehicles) {
        vehicle.drive();
    }
}

public void pickUpAll(int people){
    for (Vehicle vehicle : vehicles) {
        if (vehicle instanceof Bus) {
            ((Bus)vehicle).pickUpPassanger(people);
        }
    }
}

public void printInfo(){
    for (Vehicle vehicle : vehicles) {
        vehicle.info();
    }
}

public Vehicle get_Vehicle(int index){
    if (index > vehicles.size()) {
        throw new IndexOutOfBoundsException("the index is larger than the list");
    } else {
    return vehicles.get(index);
    }
}

public int get_numberOfVehicles(){
    return AntalVehicles;
}
    
}
