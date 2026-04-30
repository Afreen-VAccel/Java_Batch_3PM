public class DecreementLooping {

    public static void main(String[] args) {
/*print 10 to 1 in reverse order
        for(int a=10;a>=1;a--){//--> 10<=1
            System.out.println(a);
        }

        System.out.println("Outside for");
*/
        // print even number between 1 and 10
        for (int b = 1; b <= 10; b++) {//1%2==0==> 1==0
            System.out.println("=================");

            if (b % 2 == 0) {
                System.out.println("Even Number : " + b);
                System.out.println("***************");

            }
        }


        System.out.println("Outside for");

    }
}
