package se.iths.christoffer.juv25s;

import se.iths.christoffer.juv25s.dao.PersonDAO;
import se.iths.christoffer.juv25s.dao.PersonDAOImpl;

public class Main2 {
    public static void main(String[] args) {
        PersonDAO personDAO = new PersonDAOImpl();

        Person person = new Person(18, "John", "Doe", java.sql.Date.valueOf("1990-11-23"), 55000.0);
        Person person3 = new Person("Frank", "Lampard", java.sql.Date.valueOf("1983-05-13"), 200000.0);
        personDAO.insert(person3);

        Person person2 = personDAO.findById(8);
        System.out.println(person2);

        personDAO.update(person);

        personDAO.delete(15);

        personDAO.findAll();

        DatabaseConnection.getInstance().closeConnection();
    }
}
