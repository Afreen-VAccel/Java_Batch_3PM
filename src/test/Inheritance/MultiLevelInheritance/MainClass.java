package MultiLevelInheritance;

public class MainClass {


    public static void main(String[] args) {
        ClassA obj1 =new ClassA();

    ClassC obj =new ClassC();
        System.out.println(obj.a);
        System.out.println(obj.b);
        System.out.println(obj.c);
        obj.A();
        obj.B();
        obj.C();


    }
}
