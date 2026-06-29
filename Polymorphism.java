class Car{
    void sound(){
        System.out.println("car race---");
    }
}
class BMW extends Car{
    void sound(){
        System.out.println("1950");
    }
}
class Mars extends Car{
    void sound(){
        System.out.println("1977");
    }
}
public class Polymorphism{
    public static void main(String[] args) {
        Car B=new BMW();
        Car M=new Mars();

        B.sound();
        M.sound();
    }
}
