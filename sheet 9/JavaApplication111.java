

package javaapplication111;


public class JavaApplication111 {

    
    public static void main(String[] args) {

        Employee emp = new Manager("Ahmed", 10000, "IT");

        emp.displayInfo();

        if (emp instanceof Manager) {
            Manager mgr = (Manager) emp;
            System.out.println("Manager Department: " + mgr.getD());
        }
    }
}    
   

