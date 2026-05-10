public class privateAM {
    public static int a=5;

    public static void m1(){
        System.out.println("hi m1");
    }
    public  privateAM(){

        System.out.println("Constructor");
    }
    public static void main(String[] args) {
        privateAM obj= new privateAM();
        System.out.println("a : "+ a);
        obj.m1();

    }


}
