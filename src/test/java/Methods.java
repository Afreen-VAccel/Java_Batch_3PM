public class Methods {
  static  int a=2;// Non static Variable --> variable which is declared outside method and declared inside class
   int b=3;// non static Variable --> variable which is declared outside method and declared inside class
    //syntax
    // AccessModifier* modifier returnType* methodname()
    // {
   /* //
    Methods ==> 1. Static Method
            ===> 2.Non Static
            */
public void Type3(){




}
   public static void add2(){
       int b=3;//local variable
       System.out.println("add Method Starts - Static");
       System.out.println(a+b);
    }
    public void add1(){

        System.out.println("add Method Starts -Non Static");

    }
//Sybtax --> ClassName refrenceVariable = new ClassName();
public void add(int a, int b) {
        System.out.println(a + b);
    }


    public void Login(String username, String password) {
        System.out.println("Login");
    }

    public static void main(String[] args) {

        System.out.println("Main Method Starts");
        Methods obj=new Methods();
        obj.add(5,6);
        obj.add(10,27);
        obj.add(150,271);
        obj.Login("Admin","Admin123");
        obj.Login("Manager","gbfgAdmin123");
        obj.Login("HR","ghfgthAdmin123");
        obj.Login("Employee","dfdrg");

    }

}
