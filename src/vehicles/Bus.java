package vehicles;

public class Bus extends Vehicle implements PassengerCarrier {
    int seats = 10;
 
    public Bus(String model, int year){
        super(model, year);
    }

    void draw(){
        System.out.println(    "    ,_______..__________________,\n"+
                               "   /______//____________________|.\n"+
                               " `/''''/''''/|''|'|''||''| '  ' \\.\n"+
                               " /    /    / |__| |__||__|      |\n"+
                               "/----------=====================|\n"+
                               "| \\  /V\\  /    _.              |\n"+
                               "|()\\ \\W/ /()   _          _    |\n"+
                               "|   \\   /     / \\        / \\  |-( )\n"+
                               "=C========C==_| ) |--------| ) _/==] _-{_}_)\n"+
                                "\\_\\_/__..  \\_\\_/_ \\_\\_/ \\_\\_/__.__.\n");
                            
    }

    public void type(){
        System.out.println("Bus");
    }


    public void pickUpPassanger(int amount) {
        if (amount > seats) {
            throw new IllegalArgumentException("Passangers can't be more than availeble seats");
        } else {
            System.out.println("Pickt up "+amount+ " people.");
        }
    }
}

