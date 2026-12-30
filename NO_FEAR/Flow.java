
class Student{
    String name;
    int roll_no;
    static String college;


static {
    college="PWIOI";
    System.out.println(" Inside the Static Block");
}
{
    System.out.println(" Inside the Instance Block");
}
void show(){
    System.out.println("HEEELLLLOOOOOOOOOOØ");
}
static void display(){
    System.out.println("HEEELLLL Static");
}

Student (String name, int roll_no){
    this.name=name;
    this.roll_no=roll_no;
    System.out.println("HEEELLLL Constructor");
}
}
class Flow{
    public static void main(String[] args) {
         System.out.println("WOW_IT IS CRAZYYYY!!");
        Student st=new Student("Aabid", 2);
      
        st.show();
        Student.display();
    }
}