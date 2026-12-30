public class constructor {
    private int AccNo;
    private String name;
    private double balance;
    constructor(int AccNo, String name, double balance){
        this.AccNo=AccNo
        this.name=name
        this.balance=balance
    }
    public void display(){
        System.out.println(AccNo);
        System.out.println(name);
        System.out.println(balance);
    }
    public static void main(String args[]){
        constructor c= new constructor(4, "Aabid", 400);
        c.display()

    }
    
}
