public class student {
    /*
    create a student class  with attributes id,name ,marks,cname,caddress,
    ,initialize these attribute for 2 students, display the details

     */
    int id;
    String name;
    int mark ;
    static String cname;
    static String caddress;
  student(int id,String name ,int mark){
      this.id=id;
      this.name=name;
      this.mark=mark;
   ;

  }
    public static void main(String[] args) {
        student.cname="Saveetha University";
        student.caddress="Chennai";
        student obj= new student(101,"SAM",98);
        System.out.println("========================================================================");
        System.out.println("ID\t\t\tNAME\t\t\tMARKS\t\t\tCNAME\t\t\tCADDRESS");
        System.out.println("========================================================================");
        System.out.println(obj.id+"\t\t\t"+obj.name+"\t\t\t"+obj.mark+"\t\t\t"+student.cname+"\t\t\t"+student.caddress);
        student obj1= new student(102,"Sathya",99);
        System.out.println(obj1.id+"\t\t\t"+obj1.name+"\t\t"+obj1.mark+"\t\t\t"+student.cname+"\t\t\t"+student.caddress);






    }

}
