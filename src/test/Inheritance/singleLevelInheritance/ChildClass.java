package singleLevelInheritance;

public class ChildClass extends ParentClass{


        int b = 15;

        public void m2(){
            System.out.println("Hi Child class");
        }

        ChildClass(int a, int b){
            super(a);      // ✅ call parent constructor
            this.b = b;    // ✅ assign child variable
        }
    }
