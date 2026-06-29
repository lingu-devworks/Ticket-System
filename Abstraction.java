abstract class play {
  abstract void start();
    
}
class Ball extends play{
    void start(){
        System.out.println("lets playyy");
    }
}
class Bat extends play{
    void start(){
        System.out.println("Don't playyy");
    }
}
public class Abstraction{
    public static void main(String[] args) {
        play BB=new Ball();
        play CC=new Bat();

        BB.start();
        CC.start();
    }
}