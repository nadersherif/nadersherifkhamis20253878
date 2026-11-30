package javaapplication111;

public class Manager extends Employee {
    private String D;

    public Manager(String Name, double Salary, String department) {
        super(Name, Salary);
        this.D = D;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + D);
    }

    public String getD() {
        return D;
    }
}