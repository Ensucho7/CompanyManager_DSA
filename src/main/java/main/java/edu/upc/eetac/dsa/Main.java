package main.java.edu.upc.eetac.dsa;

import org.apache.log4j.Logger;

import java.util.GregorianCalendar;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class);

    public static void main(String[] args) throws MyException {
        CompanyManager cm = new CompanyManagerImpl();
        cm.addCompany("Vueling", "Companyia aèria");
        cm.addCompany("Aena", "Gestió d'aeroports");

        cm.addEmployee("Marc", "Vidal", new GregorianCalendar(1998, 3, 10).getTime(), 1800, "Vueling");
        cm.addEmployee("Anna", "Soler", new GregorianCalendar(2001, 5, 15).getTime(), 2300, "Aena");
        cm.addEmployee("Júlia", "Serra", new GregorianCalendar(2000, 7, 21).getTime(), 2100, "Vueling");

        logger.info("Empreses: " + cm.findAllCompanies());
        logger.info("Treballadors de Vueling: " + cm.employees("Vueling"));
        logger.info("Ordenats per nom: " + cm.findAllEmployeesOrderedByName());
        logger.info("Ordenats per sou: " + cm.findAllEmployeesOrderedBySalary());
    }
}
