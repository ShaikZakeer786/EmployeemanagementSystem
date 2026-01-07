package net.globalneochain.EmployeemanagementSystem;

import java.util.*;

//EmployeeService.java
//Contains all business logic (Abstraction)

//EmployeeService.java

public class EmployeeService {

 List<Employee> list = new ArrayList<>();
 Map<Integer, Employee> map = new LinkedHashMap<>();

 public void addEmployees() {
     list.add(new Employee(101, "Rasool", "Full stack developer"));
     list.add(new Employee(102, "Zakeer", " Backend Developer"));
     list.add(new Employee(103, "Rajasekhar", "keyclock"));
     list.add(new Employee(101, "Rasool", "Full stack developer")); // duplicate
 }

 public void showEmployees() {
     for (Employee e : list) {
         System.out.println(e);
     }
 }

 public void removeDuplicates() {
     Set<Employee> set = new HashSet<>(list);
     list.clear();
     list.addAll(set);
 }

 public void sortEmployees() {
     Collections.sort(list);
 }

 public void storeInMap() {
     for (Employee e : list) {
         map.put(e.getId(), e);
     }
 }

 public void getEmployeeById(int id) {
     System.out.println(map.get(id));
 }

 public void removeEmployeeSafely(int id) {
     Iterator<Employee> itr = list.iterator();
     while (itr.hasNext()) {
         if (itr.next().getId() == id) {
             itr.remove();
         }
     }
 }

 // for-each loop removal causes ConcurrentModificationException
}


