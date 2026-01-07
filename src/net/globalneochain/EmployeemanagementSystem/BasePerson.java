package net.globalneochain.EmployeemanagementSystem;

/// BasePerson.java
//Parent class for common properties

public class BasePerson {

 protected int id;
 protected String name;

 public BasePerson(int id, String name) {
     this.id = id;
     this.name = name;
 }

 public int getId() {
     return id;
 }

 public String getName() {
     return name;
 }
}

