public class JumpingStatement {

    public int add(int a, int b) {
        return a + b; // Returns the sum of a and b
    }

    public static void main(String[] args) {

//        for (int i = 0; i < 10; i++) {
//            if (i == 5) {
//                break; // Exits the loop when i equals 5
//            }
 //           System.out.println(i);
   //     }

        int num=10;
        while(num<=10){
            if (num == 5) {
                break;// Exits the loop when i equals 5
            }

            System.out.println(num);
            num--;

        }




        System.out.println("******************************************************");

        for (int j = 0; j < 10; j++) {
            if (j % 2 != 0) {
                continue; // Skips the current iteration when i is even
            }
            System.out.println(j);
        }
        System.out.println("******************************************************");

        JumpingStatement obj=new JumpingStatement();
            int sum=obj.add(500,2000);
            System.out.println(sum);

        }
    }

