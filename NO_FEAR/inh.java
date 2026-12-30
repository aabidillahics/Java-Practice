public class inh {
    public static void main(String[] args) {
Cargoplane cp =new Cargoplane();
cp.fly();
cp.carryCargo();
cp.takeoff();
cp.land();
PassengerPlane p=new PassengerPlane();
p.fly();
p.carryPassenger();
p.takeoff();
p.land();
FighterPlane c= new FighterPlane();
c.fly();
c.carrywepons();
c.takeoff();
c.land();

    }
}

class Plane {
    protected void takeoff() {
        System.out.println("taking off");
    }

   protected  void fly() {
        System.out.println("Started flying");
    }

    void land() {
        System.out.println("Started landing");
    }

}

class Cargoplane extends Plane {
    void fly() {
        System.out.println("Cargo plane is flying");

    }

    void carryCargo() {
        System.out.println("Cargo plane is carrying Cargo");

    }
}
class PassengerPlane extends Plane{
    void fly(){
        System.out.println("PassengerPlane plane is flying");

}
void carryPassenger(){
        System.out.println("Passenger  plane is carrying Passengers");
}
}

class FighterPlane extends Plane{
    void fly(){
        System.out.println("Fighter Plane plane is flying");

}
void carrywepons(){
        System.out.println("Fighterplane is carrying Weapons");

}
}

