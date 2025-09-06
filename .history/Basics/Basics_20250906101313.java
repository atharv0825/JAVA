
public class Basics {
    static int x = 10;
    // public int y = 20;
    private int z = 30;
    
    static class Hello{
        int y = 40;
        void display(){
            System.out.println(x);
        }
    }

    static void show(){
        System.out.println(x);
        // System.out.println(y);
        System.out.println(oz);
    }

    public static void main(String[] args){
        System.out.println(x);
        Basics obj = new Basics();
        // System.out.println(obj.y);
        System.out.println(obj.z);

    }
}    