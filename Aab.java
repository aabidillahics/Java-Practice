
import java.util.Scanner;
class Game{
    public static void main(String args[]){
     Umpair u= new Umpair();
     u.getNfromG(); 
     u.getNfromP1();
     u.getNfromP2();
     u.getNfromP3();
     u.comparing();
    }
}

class Player{
    int pnum;
    int PredNumber(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Kindly predict number dear Player");
        pnum=sc.nextInt();
        return pnum;
    }
}
class Guesser{
    int gnum;
    int Guessernum(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Kindly predict number dear guesser");
        gnum=sc.nextInt();
        return gnum;

    }
}
class Umpair{
    int a,n1,n2,n3;
    void getNfromG(){
        Guesser g=new Guesser();
        a= g.Guessernum();
    }
    void getNfromP1(){
       Player p1=new Player();
       n1=p1.PredNumber();
    }
    void getNfromP2(){
       Player p2=new Player();
       n2=p2.PredNumber();
    }
    void getNfromP3(){
       Player p3=new Player();
       n3=p3.PredNumber();

    }
    void comparing(){
        if(n1==a){
            System.out.println(" P1 WINS");}
        else if(n2==a){
            System.out.println(" P2 WINS");
        }
        else if(n3==a){
            System.out.println(" P3 WINS");
        }
        else{
            System.out.println(" None WINS");

        }
        }
}
