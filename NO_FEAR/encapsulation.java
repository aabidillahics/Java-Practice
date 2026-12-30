

public class encapsulation  {
    public static void main(String[] args) {

        Bank bn = new Bank();

        bn.setBalance(25000);
        bn.setName("Aabid Illahi");

        System.out.println(bn.getBalance());
        System.out.println(bn.getName());
    }
}

class Bank {

    private double balance;
    private String name;

    // Setter methods
    void setBalance(double b) {
        balance = b;
    }

    void setName(String n) {
        name = n;
    }

    // Getter methods
    double getBalance() {
        return balance;
    }

    String getName() {
        return name;
    }
}
