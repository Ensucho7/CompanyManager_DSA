package main.java.edu.upc.eetac.dsa;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

public class CompanyManagerImplTest {
    private CompanyManager cm;
    private Date birthday;

    @Before
    public void setUp() {
        cm = new CompanyManagerImpl();
        birthday = new GregorianCalendar(2000, 3, 10).getTime();
        cm.addCompany("Vueling", "Companyia aèria");
        cm.addCompany("Aena", "Gestió d'aeroports");
    }

    @Test
    public void testAddCompany() {
        Assert.assertEquals(2, cm.findAllCompanies().size());
        cm.addCompany("Iberia", "Companyia aèria");
        Assert.assertEquals(3, cm.findAllCompanies().size());
    }

    @Test
    public void testCompanyRepetida() throws MyException {
        cm.addEmployee("Anna", "Soler", birthday, 2300, "Aena");
        cm.addCompany("Aena", "Una altra descripció");

        Assert.assertEquals(2, cm.findAllCompanies().size());
        Assert.assertEquals("Anna", cm.employees("Aena").get(0).getName());
    }

    @Test
    public void testAddEmployee() throws MyException {
        cm.addEmployee("Marc", "Vidal", birthday, 1800.50, "Vueling");

        Employee e = cm.employees("Vueling").get(0);
        Assert.assertEquals("Marc", e.getName());
        Assert.assertEquals("Vidal", e.getSurname());
        Assert.assertEquals(birthday, e.getBirthday());
        Assert.assertEquals(1800.50, e.getSalary(), 0.001);
        Assert.assertTrue(cm.employees("Aena").isEmpty());
    }

    @Test(expected = MyException.class)
    public void testAddEmployeeEmpresaInexistent() throws MyException {
        cm.addEmployee("Marc", "Vidal", birthday, 1800, "Iberia");
    }

    @Test
    public void testSenseTreballadors() {
        Assert.assertTrue(cm.employees("Vueling").isEmpty());
        Assert.assertTrue(cm.employees("Iberia").isEmpty());
        Assert.assertTrue(cm.findAllEmployeesOrderedByName().isEmpty());
        Assert.assertTrue(cm.findAllEmployeesOrderedBySalary().isEmpty());
    }

    private void afegirTreballadors() throws MyException {
        cm.addEmployee("Marc", "Vidal", birthday, 1800, "Vueling");
        cm.addEmployee("Anna", "Soler", birthday, 2300, "Aena");
        cm.addEmployee("Júlia", "Serra", birthday, 2100, "Vueling");
    }

    @Test
    public void testOrdenarPerNom() throws MyException {
        afegirTreballadors();
        List<Employee> employees = cm.findAllEmployeesOrderedByName();
        Assert.assertEquals(3, employees.size());
        Assert.assertEquals("Anna", employees.get(0).getName());
        Assert.assertEquals("Júlia", employees.get(1).getName());
        Assert.assertEquals("Marc", employees.get(2).getName());

        // A Vueling el Marc ha de continuar sent el primer.
        Assert.assertEquals("Marc", cm.employees("Vueling").get(0).getName());
    }

    @Test
    public void testOrdenarPerSou() throws MyException {
        afegirTreballadors();
        List<Employee> employees = cm.findAllEmployeesOrderedBySalary();
        Assert.assertEquals(3, employees.size());
        Assert.assertEquals("Marc", employees.get(0).getName());
        Assert.assertEquals("Júlia", employees.get(1).getName());
        Assert.assertEquals("Anna", employees.get(2).getName());
    }

    @Test
    public void testMateixNomISou() throws MyException {
        cm.addEmployee("Marc", "Vidal", birthday, 1800, "Vueling");
        cm.addEmployee("Marc", "Soler", birthday, 1800, "Aena");

        Assert.assertEquals(2, cm.findAllEmployeesOrderedByName().size());
        Assert.assertEquals(2, cm.findAllEmployeesOrderedBySalary().size());
    }

    @Test
    public void testCopiaLlista() throws MyException {
        afegirTreballadors();
        List<Employee> employees = cm.employees("Vueling");
        employees.clear();
        Assert.assertEquals(2, cm.employees("Vueling").size());
    }
}
