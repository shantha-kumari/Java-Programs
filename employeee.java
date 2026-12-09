class Employee {
    int empid = 100;
    void id(){
        System.out.println(empid);

    }
}
class Maneger extends Employee{
    String department = "cse";
    void show(){
        System.out.println(department);

    }

}
class SeniorManeger extends Maneger{
    int teamsize = 10;
    void print(){
        id();
        show();
        System.out.println(teamsize);
    }
}


public class employeee{
    public static void main(String[] args){

     SeniorManeger sm = new SeniorManeger();
     sm.print();
    }
}