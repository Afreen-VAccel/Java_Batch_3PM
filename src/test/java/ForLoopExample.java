public class ForLoopExample {

    public static void main(String[] args) {
        // 5 ==> 0 1 1 2 3 5   1

        int num = 4, first = 0, second = 1;
        for (int i = 1; i <= num; i++) {
            System.out.print(first + " ");
            int n = first + second;
            first = second;
            second = n;
        }

        System.out.println();
       int n=  5 ;
        int a = 0, b = 1;
        //System.out.print(a + " " + b + " ");
        System.out.println(b+" ");

        for(int i = 3; i <=n; i++) {//3<4==>4<5
            int c = a + b;
            System.out.println("c="+c);
            System.out.print(c + " ");
            a = b;
            System.out.println("a="+a);
            b = c;
            System.out.println("b="+b);
        System.out.println();

    }
}
        }
