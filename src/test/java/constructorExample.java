public class constructorExample {
/*// syntax
    constructorExample(){

    }
    constructorExample(int a){

    }*/

    //creating non-static variables
    int a,b,c;

    //creating add constructor
    constructorExample(int m1,int m2 ){
       a=m1;
       b=m2;

    }
    //creating percentage constructor
    constructorExample(int m1,int m2 ,int m3){
        a=m1;
        b=m2;
        c=m3;

    }

    //creating method add
    public void add(){
        System.out.println("Addition : "+(a+b));

    }
    //creating method percentage
    public void percentage() {
        double percentage = ((a + b + c) / 300.0) *100;
        System.out.println("Percentage: " + percentage + "%");
    }


    public static void main(String[] args) {
        constructorExample obj=new constructorExample(60,70);
        obj.add();
        constructorExample obj1=new constructorExample(60,70,80);
        obj1.percentage();






    }
}
