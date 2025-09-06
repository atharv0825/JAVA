
public class Basics {
    static int x = 10;

    static class Hello {
        static int y = 40;

        static void display() {
            System.out.println(x);
        }
    }

    static class Hello1 {
        int y = 40;

        public void display() {
            System.out.println(x); // can access static x from outer class
        }
    }

    static void show() {
        System.out.println(x);
    }

    public static void main(String[] args) {
        System.out.println(x);
        show();
        Hello.display();

    }
}