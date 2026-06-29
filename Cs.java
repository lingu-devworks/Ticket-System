class cricket{
    int id;
    String name;
    
void display(){
    System.out.println(id+""+name);
}
}
public class Cs{
    public static void main(String[]args){
        cricket c1=new cricket();
        c1.id=33;
        c1.name="Hardik";
        
        cricket c2=new cricket();
        c2.id=45;
        c2.name="Rohit";

        cricket c3=new cricket();
        c3.id=93;
        c3.name="Bumrah";

        cricket c4=new cricket();
        c4.id=63;
        c4.name="SKY";

        cricket c5=new cricket();
        c5.id=23;
        c5.name="Tilak";

        c1.display();
        c2.display();
        c3.display();
        c4.display();
        c5.display();
    }
}