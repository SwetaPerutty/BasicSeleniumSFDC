package com.training.singleton;

public class Test {
    public void userOne(){
        Report rt = Report.getInstance(); // object 1
        System.out.println(rt.hashCode()); // hashcode is used to check the memory location of the object, if both the objects have same hashcode then they are pointing to the same memory location
    }
    public void userTwo(){
        Report rt = Report.getInstance(); // object 2
        System.out.println(rt.hashCode()); // hashcode is used to check the memory location of the object, if both the objects have same hashcode then they are pointing to the same memory location
    }

    public static void main(String[] args) {
        Test ob = new Test();
        ob.userOne();
        ob.userTwo();

        Report r = Report.getInstance(); // object 3
        System.out.println(r.hashCode()); // hashcode is used to check the memory location of the object, if both the objects have same hashcode then they are pointing to the same memory location
    }
}
/*
in the above example since the singleton class is being used we cannot create multiple instances/objects
of the Reports (Singleton) class. When we use the getInstance of the same singleton class to create objects
the memory location of all the objects will be same as they are pointing to the same memory location.
Hence, the hashcode (which is the memory location) of all the objects will be same.
when we run the code the console output of all the print statements will show the same hashcode/memory location
 */
