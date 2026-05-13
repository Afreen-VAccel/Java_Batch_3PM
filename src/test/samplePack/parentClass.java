  class parentClass {
/*
* final variable can be reinitialized
* final method cannot be overridden
* final class cannot be inherited or extended*
* */
    static int a=10;
    void m1(){
        System.out.println("HI m1 Method");
    }
    parentClass(){
        System.out.println("Constructor");
    }

}
class childClass extends parentClass{

    int b;
    @Override
    void m1(){
        System.out.println("HI m1 Method");
    }
    void m2(){
        System.out.println("HI m2 Method");
    }
     childClass(int b){
        this.b=b;
        System.out.println("Constructor");

    }
}

class MainSampleClass{

    public static void main(String[] args) {
        childClass obj=new childClass(10);
        parentClass obj1=new parentClass();

    }



}