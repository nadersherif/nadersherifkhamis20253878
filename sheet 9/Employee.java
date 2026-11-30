

package javaapplication111;


public class Employee {
    protected String N;
    protected double S;

    public Employee(String N, double S) {
        this.N = N;
        this.S = S;
    }

    protected void displayInfo() {
        System.out.println("Name: " + N);
        System.out.println("Salary: " + S);
    }
}

