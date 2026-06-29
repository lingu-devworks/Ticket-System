

class Database{
    static Database obj = new Database();
    private Database(){
        System.out.println("Object Created Successfully");
    }
    static Database getObject(){
        return obj;
    }
}
public class SinglePattern {
    public static void main(String[] args) {
        Database d1 = Database.getObject();
        Database d2 = Database.getObject();
        System.out.println(d1 == d1);
    }
}
