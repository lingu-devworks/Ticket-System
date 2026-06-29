class person{
    private int id;

    public void show(int id){
        this.id=id;
    }
    public int getId(){
        return id;
    }
}
public class Encapsulation{
    public static void main(String[]args){
        person zoro=new person();
        zoro.show(5000);
        System.out.print(zoro.getId());
    }
}