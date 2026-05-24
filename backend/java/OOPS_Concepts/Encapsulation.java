package OOPS_Concepts;

class Employee{
    private int empId;
    private String empName;

    public void setEmpId(int empId){
        this.empId = empId;
    }

    public int getEmpId(){
        return empId;
    }

    public void setEmpName(String empName){
        this.empName = empName;
    }

    public String getEmpName(){
        return empName;
    }

    public void display(){
        System.out.println(this.empId + " : " + this.empName);
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        emp1.setEmpId(3001);
        emp1.setEmpName("Swapnika");
        emp1.display();

        Employee emp2 = new Employee();
        emp2.setEmpId(3002);
        emp2.setEmpName("Kiruthika");
        emp2.display();

        Employee emp3 = new Employee();
        emp3.setEmpId(3003);
        emp3.setEmpName("Hemalatha");
        emp3.display();
    }
}
