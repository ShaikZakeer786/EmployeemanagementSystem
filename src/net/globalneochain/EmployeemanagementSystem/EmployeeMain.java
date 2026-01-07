package net.globalneochain.EmployeemanagementSystem;

//EmployeeMain.java

public class EmployeeMain {

 public static void main(String[] args) {

     EmployeeService service = new EmployeeService();

     service.addEmployees();
     service.showEmployees();
     
     System.out.println("--------------------------------");

     System.out.println("After removing duplicates");
     service.removeDuplicates();
     service.showEmployees();
     
     System.out.println("--------------------------------");

     System.out.println("After sorting");
     service.sortEmployees();
     service.showEmployees();

     service.storeInMap();
     
     System.out.println("--------------------------------");

     System.out.println("Get employee by ID 102");
     service.getEmployeeById(102);
     
     System.out.println("--------------------------------");

     System.out.println("After safe removal");
     service.removeEmployeeSafely(103);
     service.showEmployees();
 }
 
}

