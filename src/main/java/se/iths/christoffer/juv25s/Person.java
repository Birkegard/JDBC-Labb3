package se.iths.christoffer.juv25s;

import java.sql.Date;

public class Person {
    private int person_id;
    private String first_name;
    private String last_name;
    private java.sql.Date dob;
    private double income;

    public Person(int person_id, String first_name, String last_name, Date dob, double income) {
        this.person_id = person_id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.dob = dob;
        this.income = income;
    }

    public Person(String first_name, String last_name, Date dob, double income) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.dob = dob;
        this.income = income;
    }

    public int getPerson_id() {
        return person_id;
    }

    public void setPerson_id(int person_id) {
        this.person_id = person_id;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

    public double getIncome() {
        return income;
    }

    public void setIncome(double income) {
        this.income = income;
    }

    @Override
    public String toString() {
        return "Person{" +
                "person_id=" + person_id +
                ", first_name='" + first_name + '\'' +
                ", last_name='" + last_name + '\'' +
                ", dob=" + dob +
                ", income=" + income +
                '}';
    }
}
