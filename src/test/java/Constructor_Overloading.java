
public class Constructor_Overloading {

         int id;
        String name;

        // Default constructor
        Constructor_Overloading()
        {
            id = 0;
            name = "Unknown";

            System.out.println("Default Constructor Called");
        }

        // Constructor with one parameter
        Constructor_Overloading(int i)
        {
            id = i;
            name = "Not Assigned";

            System.out.println("One Parameter Constructor Called");
        }

        // Constructor with two parameters
        Constructor_Overloading(int i, String n)
        {
            id = i;
            name = n;

            System.out.println("Two Parameter Constructor Called");
        }

        void display()
        {
            System.out.println("ID : " + id);
            System.out.println("Name : " + name);
        }
    }

     class Main {
        public static void main(String[] args) {
            // Calling default constructor
            Constructor_Overloading s1 = new Constructor_Overloading();
            s1.display();

            System.out.println();

            // Calling constructor with one parameter
            Constructor_Overloading s2 = new Constructor_Overloading(101);
            s2.display();

            System.out.println();

            // Calling constructor with two parameters
            Constructor_Overloading s3 = new Constructor_Overloading(102, "Arun");
            s3.display();
        }
    }

