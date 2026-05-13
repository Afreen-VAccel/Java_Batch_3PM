public  class FinalExampleParent {
/*Definition
The final modifier is used to restrict changes.
•	final variable → value cannot change
•	final method → cannot override
•	final class → cannot inherit
________________________________________
Syntax
final datatype variableName = value;
*/
    final void display() {
    System.out.println("No parameter");
    }

    void display(int a) {
        System.out.println("With parameter");
    }


        }
class FinalExampleChild extends FinalExampleParent{
//    @Override
//    void display() {
//        System.out.println("No parameter");
//    }
    @Override
    void display(int a) {
        System.out.println("With parameter");
    }
}
class FinalExampleMain{
    public static void main(String[] args) {

        final int number = 100;
          System.out.println(number);

        // number = 200; // Error

        FinalExampleChild obj= new FinalExampleChild();
        obj.display(20);
    }
}
