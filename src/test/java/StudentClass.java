public class StudentClass {
    String Name;
    double Price;
    String colour;
    StudentClass(String a, double b,String c ){
        Name=a;
        Price=b;
        colour=c;
    }




    public static void main(String[] args) {
        StudentClass obj=new StudentClass("LG",100000,"Red");
        StudentClass obj1=new StudentClass("VIVO",50000,"Black");
        StudentClass obj2=new StudentClass("SAMSUNG",80000,"Silver");
        StudentClass obj3=new StudentClass("IPHONE",120000,"Gold");
        System.out.println("===============================================");

        System.out.println("Name\t\t\tPrice\t\t\tColour");
        System.out.println("===============================================");

        System.out.println(obj.Name+"\t\t\t"+obj.Price+"\t\t\t"+obj.colour);
        System.out.println(obj1.Name+"\t\t\t"+obj1.Price+"\t\t\t"+obj1.colour);
        System.out.println(obj2.Name+"\t\t\t"+obj2.Price+"\t\t\t"+obj2.colour);
        System.out.println(obj3.Name+"\t\t\t"+obj3.Price+"\t\t\t"+obj3.colour);



    }



}
