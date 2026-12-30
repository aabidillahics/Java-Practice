    // constructor calls another constructor

class Student
{
    int age;
    String name;
Student()
{
    this("yash", 19);
    System.out.println("Name"+ name);
    System.out.println("Age"+ age);
}
Student(String n, int a)
{  this.name=n;
    this.age=a;
    System.out.println("Constructor Chaining Sucessfully");
}
}
class constructor_Chaining {
    public static void main(String[] args) {
        Student st =new Student();
    }
}
