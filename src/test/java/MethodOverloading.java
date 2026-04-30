public class MethodOverloading {
    /*

    Method overloading --> one task performing in multiple ways
    condition
     method name should be same
     parameter should differ from three pov
     1.length
     2.3sequence
.type


    add two integer
    add two double value
    add three float value
     */

    public void add(){

        System.out.println("Hi");
    }
    public void add1(int a, int b) {

        System.out.println("Sum of integer (a+b) :" + (a + b));
    }
    public void add2(int a , double b) {

        System.out.println("Sum of integer (a+b) :" + (a + b));
    }
    public void add3(double a , int b) {

        System.out.println("Sum of integer (a+b) :" + (a + b));
    }


    public void add(double a, double b) {

        System.out.println("Sum of double values (a+b) :" + (a + b));
    }
    public void add(float a, float b ,float c) {

        System.out.println("Sum of float Values (a+b+c) :" + (a + b + c));
    }
        public static void main(String[] args) {
            MethodOverloading obj= new MethodOverloading();
            obj.add();
            obj.add(2,6);
            obj.add(20.9,60.3);
            obj.add(1.10f,3.2f,5.1f);
    obj.add(1.1,50);
    obj.add(50,1.1);
        }

}





