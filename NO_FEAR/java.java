public class java {
    public static void main(String[] args) {
        Plane p=new Cargo();
        p.fly();
       
        p=new Passanger();
        p.fly();
    }
}
    class Plane{
        void fly(){
            System.out.println(" Plane fly");
        }
    }
    class Cargo extends Plane{
        void fly(){
            
            System.out.println(" Cargo fly");
        }
        void take{
            Super.fly();
        }
    }
    class Passanger extends Plane{
        void fly(){
            System.out.println(" Passanger fly");
        }
    }
