import java.util.Scanner;

public class scanner {
  /*
    Step 1 = import scanner
    Step2 =  Scanner sc = new Scanner(Syntem.in);
    Step3 = int a =sc.
   */

    public static void main(String[] args) {
        System.out.println("Enter a Value : ");
        Scanner sc = new Scanner(System.in);

        float a = sc.nextFloat();
        System.out.println("a Value :"+a);

        System.out.println("Enter b Value : ");
        long b = sc.nextLong();
        System.out.println("b Value :"+b);

        float c=a+b;
        System.out.println(c);


//        if(a%2==0){
//            System.out.println(a+" is Even Number");
//        }
//        else {
//            System.out.println(a+ " is odd number");
//        }
    }

}
