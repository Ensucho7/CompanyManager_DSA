package main.java.edu.upc.eetac.dsa;

import org.apache.log4j.Logger;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class CompanyManagerImpl implements CompanyManager {
    private static final Logger logger = Logger.getLogger(CompanyManagerImpl.class);
    private final HashMap<String, Company> companies = new HashMap<>();

    @Override
    public void addCompany(String companyName, String description) {
        // Si ja existeix i faig un altre put, perdo els treballadors que tenia.
        if (companies.containsKey(companyName)) {
            logger.warn("Ja existeix l'empresa " + companyName);
            return;
        }
        companies.put(companyName, new Company(companyName, description));
    }

    @Override
    public void addEmployee(String name, String surname, Date birthday, double salary,
                            String companyName) throws MyException {
        Company company = companies.get(companyName);
        if (company == null) {
            throw new MyException("No existeix l'empresa " + companyName);
        }
        company.addEmployee(new Employee(name, surname, birthday, salary));
    }

    // Ajunto els treballadors de totes les empreses en una altra llista.
    private List<Employee> allEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (Company company : companies.values()) {
            employees.addAll(company.getEmployees());
        }
        return employees;
    }

    @Override
    public List<Employee> findAllEmployeesOrderedByName() {
        List<Employee> employees = allEmployees();
        employees.sort(Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER));
        return employees;
    }

    @Override
    public List<Employee> findAllEmployeesOrderedBySalary() {
        List<Employee> employees = allEmployees();
        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        return employees;
    }

    @Override
    public List<Employee> employees(String company) {
        Company c = companies.get(company);
        if (c == null) {
            return new ArrayList<>();
        }
        return c.getEmployees();
    }

    @Override
    public List<Company> findAllCompanies() {
        return new ArrayList<>(companies.values());
    }
}
