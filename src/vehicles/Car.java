package vehicles;

public class Car extends Vehicle {
    int horsePower;

    public Car(String model, int year, int horsePower){
        super(model, year);
        this.horsePower = horsePower;
    }

    void draw(){
        System.out.println("        __-------__\r\n" + //
                        "      / _---------_ \\\r\n" + //
                        "     / /           \\ \\\r\n" + //
                        "     | |           | |\r\n" + //
                        "     |_|___________|_|\r\n" + //
                        " /-\\|                 |/-\\\r\n" + //
                        "| _ |\\       0       /| _ |\r\n" + //
                        "|(_)| \\      !      / |(_)|\r\n" + //
                        "|___|__\\_____!_____/__|___|\r\n" + //
                        "[_________|MEIN1|_________] \r\n" + //
                        " ||||     ~~~~~~~~    ||||\r\n" + //
                        " `--'                 `--'");
    }

    public void type(){
        System.out.println("Car");
    }

    public void revEngine(){
        System.out.println("REV");
    }
}

