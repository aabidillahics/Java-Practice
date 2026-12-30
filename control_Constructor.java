import java.util.Scanner;
class control_Constructor{
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Kindly Enter int a");
        
        int a=sc.nextInt();
        System.out.println("Kindly Enter int b");
        int b=sc.nextInt();
        int res= a+b;
        System.out.println("Sum is " + res);
        
    }
}