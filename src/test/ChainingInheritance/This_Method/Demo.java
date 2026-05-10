package This_Method;

class Demo {
    int number1;
    double number2;

    //Default Constructor
    Demo(){
    this(10);
        System.out.println("Default constructor");
    }
    //Parameterized Constructor
    Demo(int number1){
    this(3.14);
     this.number1=number1;
        System.out.println();
        System.out.println(number1);
        System.out.println("Parameterized constructor1");
    }
    //Parameterized Constructor2
    Demo(double number2){
        this.number2=number2;
        System.out.println();
        System.out.println(number2);
        System.out.println("Parameterized constructor2");
    }

    public static void main(String[] args) {
      Demo obj=new Demo();
    }
}


