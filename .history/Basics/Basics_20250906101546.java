
public class Basics {
    static int x = 10;

    
    static class Hello{
        static int y = 40;
        static void display(){
            System.out.println(x);
        }
    }

    static void show(){
        System.out.println(x);
    }

    public static void main(String[] args){
        System.out.println(x);
        Basics obj = new Basics();
        show();
        

    }
}    