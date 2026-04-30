public class Operators {

    public static void main(String[] args) {
        //assignment Operator
        //simple Assignment
        int a=10;
        int c=5;
        System.out.println("a");

        // +=
        c+=5;//c=c+5//
        a+=10;//a=a+10//
        System.out.println(a+"\t"+c);

        c-=20;//c=c-20
        a*=2;//a=a*2//
        System.out.println(c);
        System.out.println(a);
        a%=4;
        System.out.println(a);
        a=-9;
        //Relational Operators
        // ==,!=,<=,>=,  a=0,b=5,c=-10
        int b=5;
        System.out.println(a>c);//true
        System.out.println(a<c);//false
        System.out.println(a!=c);//true
        System.out.println(a>=c);//true
        System.out.println(a<=c);//false
        System.out.println(b=c);

        //Logical Operator

        //&& || --
int x=15,y=56;
       // System.out.println((num1>num2)&&(num1!=num2));//false
       // System.out.println((num1>num2)||(num1!=num2));//false

// syntax ===>  Condition?(True:false)
      //  conditional Operator
        int z=x>y?x:y;
        System.out.println(z);



//        boolean p1;
//        boolean p=false;// variale decalration & initialization
//
//        boolean result = !p;
//        System.out.println("Value of a :" +p);//true
//        System.out.println(result);//false
//
//        num1=25;//re-initialize
//        System.out.println(num1);
//        final int v=16;
//        final int v=20;









        c=c+a;
    }
}
