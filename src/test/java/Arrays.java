public class Arrays {

    /*
     * Definition
     *  Array is finite set of homogeneous values
     *  finite ==> fixed in size
     *  set ===> group of value
     * Homogeneous ==> all the values will be same datatype
     * //Syntax
     * datatype[] arrayname=new datatype[size];
     * int[] arr=new int[5];//using dimention
     * int[] arr={2,4,6,7,10};//using array initialization
     *    /*
    for(datatype var : arrname){

    }
     */

        public static void main(String[] args) {
// 1. Student Marks
            int[] marks = {80, 75, 90, 85, 70};
            int totalmarks = 0;
            for (int i = 0; i < marks.length; i++) {
                totalmarks += marks[i];
            }

            double percentage = (totalmarks / (marks.length * 100.0)) * 100;

            System.out.println("Total Marks: " + totalmarks);
            System.out.println("Percentage: " + percentage + "%");

// Real use: School/college result calculation system
            System.out.println("**************************************************************");
//2. Shopping Cart Prices

            double[] prices = {199.99, 299.50, 150.75, 89.00};

            double totalprices = 0;

            for (double price : prices) {
                totalprices += price;
            }

            System.out.println("Total Bill: ₹" + totalprices);

//👉 Real use: E-commerce apps (Amazon, Flipkart)
            System.out.println("**************************************************************");

// 3. Employee Salaries

            int[] salaries = {25000, 30000, 28000, 35000};

            int highest = salaries[0];

            for (int salary : salaries) {
                if (salary > highest) {
                    highest = salary;
                }
            }

            System.out.println("Highest Salary: " + highest);

// Real use: HR systems
            System.out.println("**************************************************************");

//4. Game Scores

            int[] scores = {10, 20, 15, 30, 25};

            int maxScore = scores[0];

            for (int score : scores) {
                if (score > maxScore) {
                    maxScore = score;
                }
            }
            System.out.println("Highest Score: " + maxScore);
      // Real use: Games, leaderboards
            System.out.println("**************************************************************");

// 5. Temperature Tracking

            int[] temp = {30, 32, 31, 29, 35};

            int sum = 0;

            for (int t : temp) {
                sum += t;
            }

            double avg = sum / (double) temp.length;

            System.out.println("Average Temperature: " + avg);

        }
    }