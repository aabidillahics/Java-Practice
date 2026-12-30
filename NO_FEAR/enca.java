
class Studentss {

    private static Studentss obj;

    private Studentss() {
        System.out.println("Aabid Illahi");
        System.out.println("Aaasif AI");
    }

    static Studentss getobject() {

        if (obj == null) {
            obj = new Studentss();
        }

        return obj;
    }
}

class enca
{
    public static void main(String args[]) {

        Studentss y = Studentss.getobject();
        Studentss x = Studentss.getobject();

        if (x == y) {
            System.out.println("Good");
        }
    }
}
