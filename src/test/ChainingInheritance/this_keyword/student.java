package this_keyword;

class Student {
String name ;
int age;

    Student(String name,int age){
        this.name=name;
this.age=age;

    }
void display(){
    System.out.println("Name: "+name);
    System.out.println("Age : "+age);

    }

    public static void main(String[] args) {
        Student obj  =new Student("Arun",20);
        obj.display();
    }
}