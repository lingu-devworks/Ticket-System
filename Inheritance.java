class Animal{
    void spark(){
        System.out.println("Animal make Sound");
    }
}
class Dogs extends Animal{
    void bark(){
        System.out.println("Dogs can Barksss");
    }
}
class Cats extends Animal{
    void Meow(){
        System.out.println("Meow Meowwww");
    }
}
public class Inheritance{
    public static void main(String[]args){
        Dogs d1=new Dogs();
        Cats c1=new Cats();

        d1.spark();
        d1.bark();
        c1.spark();
        c1.Meow();
    }
}