public class Type3Methods {

public  String method1(){

    System.out.println("method1 Starts");
    return "Java";
}

public double method2()
{
    double  a=5;
    double b=50;
    double c=47;
    // double d=c+a+b;
    return c+a+b;

}
// write a method that accept one int ,one double ,one string  and return boolean value


 public  boolean method3(int s,double p,String name){

    return true;
 }
    public static void main(String[] args) {
        System.out.println("main Method Starts");
        Type3Methods obj= new Type3Methods();
//        String x=obj.method1();
//        System.out.println(x);

//        double t=obj.method2();
//        System.out.println(t);

        boolean y=obj.method3(30,98.5,"Hello");
        System.out.println(y);
        System.out.println("main Method Ends");

    }
}
