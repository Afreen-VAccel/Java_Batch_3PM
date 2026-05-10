package HybridInheritance;

public class MainClass {


    public static void main(String[] args) {
        ClassD obj =new ClassD();
        System.out.println(obj.a);
        System.out.println(obj.c);
        System.out.println(obj.d);
        obj.A();
        obj.C();
        obj.D();
        obj.B();
        System.out.println("**********************************");
//        ClassB obj1 =new ClassB();
//        System.out.println(obj1.a);
//        System.out.println(obj1.b);
//        obj1.B();
//        obj1.A();


    }
}
