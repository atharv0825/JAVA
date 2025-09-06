
public class Basics {
    static int x = 10;

    static class Hello {  // static nested class
        static int y = 40; // static variable

        static void display() {     // static method
            System.out.println(x);
        }
    }

    static class Hello1 {
        int y = 40; // instance variable

        public void display() {    // instance method
            System.out.println(x); 
        }
    }

    static void show() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        System.out.println(x);
        show();
        Hello.display(); // calling static method of static nested class all element are static so it can access static member of outer class

        Hello1 h = new Hello1(); // creating instance of static nested class
        h.display(); // calling instance method of static nested class instance method can access static member of outer class
        System.out.println(h.y); // accessing instance variable of static nested class
        //it requires object to access instance member of static nested class
    }
}