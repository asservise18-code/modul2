package com.example.modul2.model;

public class Employee {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;

    public Employee() {
    }
/*

    public Employee(String password, String role, String email, String lastName, String firstName) {
        this.password = password;
        this.role = role;
        this.email = email;
        this.lastName = lastName;
        this.firstName = firstName;
    }
*/

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
