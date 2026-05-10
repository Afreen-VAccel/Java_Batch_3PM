package singleLevelInheritance;

public class MainClass {


    public static void main(String[] args) {
//            ParentClass PC =new ParentClass();
//            System.out.println(PC.a);
//            PC.m1();




        ChildClass CC=new ChildClass(5,6);
        CC.m1();
        System.out.println("a = "+CC.a);
        CC.m2();
        System.out.println("b = "+CC.b);

    }
}
