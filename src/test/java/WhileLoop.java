import java.util.Scanner;

public class WhileLoop {
    public static void main(String[] args) {


        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the Number1 : ");
        byte num1=sc.nextByte();
        System.out.println("Enter the Number2 : ");
        byte num2=sc.nextByte();


//        int i=1;int sum=0;
//        while(i<=10){
//        sum=sum+i;
//            i++;
//                    }
//        System.out.println(sum);

        do{
            System.out.println(num1);
            num1++;
        }while(num1>=num2);



    }
}
