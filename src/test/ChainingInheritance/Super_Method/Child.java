package Super_Method;

class Child extends Parent {
    Child() {
        super(20,33); // calls parent class constructor
        System.out.println("Child constructor");
        System.out.println("a : "+a);
        System.out.println("b : "+b);
    }
}