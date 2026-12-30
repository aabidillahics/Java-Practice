
public class Student{
public static void main(String args[]){
    Students st= new Students();
    st.setName("AABID");
    System.out.println(st.setMarks());
    System.out.println(st.setroll_no());

}
}

public class Students {
    private int roll_no;
    private String name;
    private int marks;
    public void setroll_no(int a){
        roll_no=a;
    }
    public void setName(String n){
        name=n;
    }
    public void setMarks (int m){
        if (m>0 && m<100){
           marks=m;
           System.out.println(marks);
        }
        else{
            System.out.println("Invalid Marks input");
        }
    }
    public int getroll_no(){
        return roll_no;
    }
        public String name(){
        return name;

    }
  


    }
