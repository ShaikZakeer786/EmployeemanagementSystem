package net.globalneochain.EmployeemanagementSystem;

//Employee.java
import java.util.Objects;

public class Employee extends BasePerson implements Comparable<Employee> {

 private String department;

 private static final String COMPANY_NAME = "Konic Technologies";

 public Employee(int id, String name, String department) {
     super(id, name);
     this.department = department;
 }

 public String getDepartment() {
     return department;
 }

 public static String getCompanyName() {
     return COMPANY_NAME;
 }

 @Override
 public int compareTo(Employee e) {
     return this.id - e.id;
 }

 @Override
 public boolean equals(Object obj) {
     if (this == obj) return true;
     if (!(obj instanceof Employee)) return false;
     Employee e = (Employee) obj;
     return this.id == e.id;
 }

 @Override
 public int hashCode() {
     return Objects.hash(id);
 }

 @Override
 public String toString() {
     return id + " " + name + " " + department + " " + COMPANY_NAME;
 }
}



