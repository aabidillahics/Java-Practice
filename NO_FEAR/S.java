public class S {
    public static void main(String args[]){
        Students sb=new Students();
        sb.setroll_no(5);
        sb.setname("Aabid");
        sb.setmarks(30);
        System.out.println(sb.getrollno());
        System.out.println(sb.getname());

    }
    
}
class Students{
    private int roll_no;
    private String name;
    private int marks;
    //setter method;
    void setroll_no(int r){
        roll_no=r;
    }
    void setname(String n){
        name=n;
    }
    void setmarks(int m){
        if (m>0 && m<100){
            marks=m;
        }
             
    }
    int getrollno(){
        return roll_no;
    }
    String getname(){
        return name;

    }
    int getmarks(){
        return marks;
    }
}
