public class methodoverloadingEg2 {

    /*
   Area
   1.square ===> a*a
   2.Rectangle ===> length*breadth
   3.Triangle ===>0.5*base*Height

     */
 public void area(int a){
     System.out.println("Area of Square : "+(a*a));
 }
    public void area(int length, int breadth){
        System.out.println("Area of Rectangle : "+(length*breadth));
    }

    public void area(double base ,int height){
        System.out.println("Area of Triangle : "+(0.5*base*height));
    }

    public static void main(String[] args) {
        methodoverloadingEg2 obj=new methodoverloadingEg2();
        obj.area(2);
        obj.area(4,7);
        obj.area(5.5,7);
         }


}
