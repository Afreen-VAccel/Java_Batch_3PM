public class patterns {
    public static void main(String[] args) {

    /*
    🔵 Pattern-Based Questions
Print triangle pattern
*
**
***
****
*/
        int row = 4;
        int col=4;
        for (int i = 1; i <= row; i++) {
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <= row; i++) {
            for (int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        System.out.println("========================================================================");
/*
 Reverse triangle
****
***
**
*
*/
int r=4;
int c=4;
for(int i=r;i>=1;i--){
    for(int j=1;j<=i;j++){
        System.out.print("*");
    }
    System.out.println();
}
        System.out.println("===============================");
        for(int i=4;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j);

            }
            System.out.println();
        }
    /*
Number triangle
1
12
123
1234

     */

    /*
Pyramid pattern
   *
  ***
 *****
*******
     */
        System.out.println("========================================================================");
/*
   Diamond pattern
      *
     ***
    *****
   *******
    *****
     ***
      *
*/

        int n = 4;

// Upper triangle
        for(int i = 1; i <= n; i++) {

            // spaces
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // stars
            for(int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }

// Lower triangle
        for(int i = n - 1; i >= 1; i--) {

            // spaces
            for(int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // stars
            for(int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            System.out.println();
        }
            }
        }



