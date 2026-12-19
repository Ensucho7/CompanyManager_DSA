package main.java.edu.upc.eetac.dsa;

import java.util.Date;

public class Employee {
    private final String name;
    private final String surname;
    private final Date birthday;
    private final double salary;

    public Employee(String name, String surname, Date birthday, double salary) {
        this.name = name;
        this.surname = surname;
        this.birthday = new Date(birthday.getTime());
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public Date getBirthday() {
        return new Date(birthday.getTime());
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " " + surname + " (" + salary + " EUR)";
    }
}
