class maths{
    int add(int x, int y){
        return x+y;
    }
    double add(double x, double y){
        return x-y;
    }
    int mul(int x, int y,int z){
        return x*y*z;
    }
    int div(int x, int y){
        return x/y;
    }
    int mod(int x, int y){
        return x%y;
    }
}
public class Over{
    public static void main(String[]args){
        maths m=new maths();
        System.out.println(m.add(33,45));
        System.out.println(m.add(63,99));
        System.out.println(m.mul(3,33,333));
        System.out.println(m.div(128,6));
        System.out.println(m.add(63,26));
    }
        
    }
    
    
