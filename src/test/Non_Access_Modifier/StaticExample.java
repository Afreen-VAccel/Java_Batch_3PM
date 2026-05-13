public class StaticExample {

        static String college = "ABC College";

        void display() {
            System.out.println(college);
        }
    }

     class StaticExampleMain {

        public static void main(String[] args) {

            System.out.println(StaticExample.college);
            StaticExample s1 = new StaticExample();
            StaticExample s2 = new StaticExample();

            s1.display();
            s2.display();
        }
    }


