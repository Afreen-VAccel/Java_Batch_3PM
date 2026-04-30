public class Variable {

    public static void main(String[] args) {

     // System.out.println("welcome");
       // Variable- named memory location
        int a=1;
        System.out.println(a);
        String name;// variable declaration
        name = "satya";//variable initialization
        System.out.println("Before Reinitialization Name ="+name);
        String name1 = "Rhagav";//variable declaration and initialization
        System.out.println("After Reinitialization Name ="+name);

        // DtatType
        //interger
        //byte - 8bit
        //short -2 byte
        //int - 4 byte
        //long - 8 byte

        //decimal Values
        //float -4 byte
        //double -8 bytes

        //char - 2byte
        //boolean -1 bit

        byte age=30;
        System.out.println("Age : "+age);
        short empId=12345;
        System.out.println("empId :"+ empId );
        int salary= 900000;
        System.out.println("salary :"+ salary );
        long phone= 9876543210l;
        System.out.println("phone :"+ phone );
        float temperature =98.56f;
        System.out.println("temperature : "+temperature);
        double pie=3.1412887998799996;
        System.out.println("pie :" +pie);
        char x='a';
        System.out.println("x :"+x);
        boolean b=true;
        System.out.println(b+"\n"+x);
        System.out.println(b+"\t"+x);
    }
}
