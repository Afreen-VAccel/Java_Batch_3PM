/*
public class ThisKeyword {
    class Parent {

        int a;

        Parent() {
            System.out.println("Parent Default Constructor");
        }

        Parent(int a) {
            this.a = a;
            System.out.println("Parent Parameterized Constructor: " + a);
        }
    }

    class Child extends Parent {

        int b;

        // Constructor 1
        Child() {
            this(10, 20);   // ✅ calls another constructor in same class
            System.out.println("Child Default Constructor");
        }

        // Constructor 2
        Child(int a, int b) {
            super(a);       // ✅ calls parent constructor
            this.b = b;     // ✅ current class variable
            System.out.println("Child Parameterized Constructor: " + b);
        }

        void display() {
            System.out.println("a = " + a); // from parent
            System.out.println("b = " + b); // from child
        }
    }

    public class Main {
        public static void main(String[] args) {

            Child obj = new Child();
            obj.display();

        }
    }
}
*/
