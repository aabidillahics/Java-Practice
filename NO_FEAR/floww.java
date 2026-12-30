public class floww {
    public static void main(String[] args) {
        System.out.println("C");
        Std t= new Std();
        Std t1= new Std();
    }
}
class Std{
    static {
        System.out.println("A");
    }
    {
        System.out.println("B");
    }
}
// start time pay pehlay sb static cheezay chaltee hai; main b c hai; and then hr object bnany pay instance wala block call hoojayega menas run hoojayega