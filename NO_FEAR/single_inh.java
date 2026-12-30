public class single_inh{
    public static void main(String[] args) {
        Dog d=new Dog();
        d.eating();
        d.bark();
    }
    
}
class Animal{
    void eating(){
        System.out.println("Eating tastey fooooooooooooood!!");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Cong you are barking well!!");
    }

}
//method mai () lagaana padtaa hai,, classs mai nhi bro remmberrr,
//this is called Single level Inheritancee!!!!
