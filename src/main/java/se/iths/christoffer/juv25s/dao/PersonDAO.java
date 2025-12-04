package se.iths.christoffer.juv25s.dao;

import se.iths.christoffer.juv25s.Person;

import java.util.List;

public interface PersonDAO {
    void insert(Person person);

    List<Person> findAll();

    Person findById(Integer id);

    void update(Person person);

    void delete(Integer id);
}
