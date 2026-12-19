package main.java.edu.upc.eetac.dsa;

import java.util.ArrayList;
import java.util.List;

public class Company {
    private final String name;
    private final String description;
    private final List<Employee> employees;

    public Company(String name, String description) {
        this.name = name;
        this.description = description;
        this.employees = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    void addEmployee(Employee employee) {
        this.employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(this.employees);
    }

    @Override
    public String toString() {
        return name + " (" + description + ")";
    }
}
