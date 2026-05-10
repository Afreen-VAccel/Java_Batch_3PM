package HieraricalInheritance;

public class MainClass {


    public static void main(String[] args) {
    ClassC obj =new ClassC();
        System.out.println(obj.a);
        System.out.println(obj.c);
        obj.A();
        obj.C();
        System.out.println("**********************************");
        ClassB obj1 =new ClassB();
        System.out.println(obj1.a);
        System.out.println(obj1.b);
        obj1.A();
        obj1.B();


    }
}
