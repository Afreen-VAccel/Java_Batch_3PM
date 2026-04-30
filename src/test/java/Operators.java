public class Operators {
    public void assignment(){
        int a=10;
        int c=5;
        // +=
        c+=5;//c=c+5//
        a+=10;//a=a+10//
        System.out.println(a);
        System.out.println(c);
        c=c+a;
    }
    public static void print1(){

        System.out.println("Hello, Java!");
    }

    public static void main(String[] args) {

        System.out.println("Main Starts");
        print1();

    }
}
