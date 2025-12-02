package vehicles;

public abstract class Vehicle implements Drivable{
    String model;
    int year;

    Vehicle(String model, int year){
        this.model = model;
        if (year < 1885 ) {
            throw new IllegalArgumentException("the model year of a car can't be older than 1885");
        } else {
            this.year = year;
        }
    }

    void info(){
        System.out.println("Model: "+this.model+", Årsmodel: "+this.year);
    }

    public void drive()
    {
        System.out.println("Vroooooooooooooooooom");
    }


    abstract void draw();
    abstract void type();
}
