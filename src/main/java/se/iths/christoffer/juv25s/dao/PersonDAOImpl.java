package se.iths.christoffer.juv25s.dao;

import se.iths.christoffer.juv25s.DatabaseConnection;
import se.iths.christoffer.juv25s.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonDAOImpl implements PersonDAO {

    //DatabaseConnection connection;

    @Override
    public void insert(Person person) {
        String sqlInsert = "INSERT INTO person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";
        Connection conn = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(sqlInsert)) {
            pstmt.setString(1, person.getFirst_name());
            pstmt.setString(2, person.getLast_name());
            pstmt.setDate(3, person.getDob());
            pstmt.setDouble(4, person.getIncome());

            int rowsInserted = pstmt.executeUpdate();

            System.out.println("\nAntal rader infogade: " + rowsInserted);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Person> findAll() {
        List<Person> list = new ArrayList<>();
        String sqlFindAll = "SELECT * FROM person";
        Connection conn = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(sqlFindAll)) {

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("person_id");
                    String first = rs.getString("first_name");
                    String last = rs.getString("last_name");
                    java.sql.Date dob = rs.getDate("dob");
                    double income = rs.getDouble("income");

                    System.out.println(id + ": " + first + " " + last + " - " + dob + " - " + income);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Person findById(Integer id) {
        String sqlFindById = "SELECT * FROM person WHERE person_id = ?";
        Connection conn = DatabaseConnection.getInstance().getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement(sqlFindById)) {
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Person(
                            rs.getInt("person_id"),
                            rs.getString("first_name"),
                            rs.getString("last_name"),
                            rs.getDate("dob"),
                            rs.getDouble("income")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void update(Person person) {
        String sqlUpdate = "UPDATE person SET first_name = ?, last_name = ?, dob = ?, income = ? WHERE person_id = ?";
        Connection conn = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(sqlUpdate)) {
            pstmt.setString(1, person.getFirst_name());
            pstmt.setString(2, person.getLast_name());
            pstmt.setDate(3, person.getDob());
            pstmt.setDouble(4, person.getIncome());
            pstmt.setInt(5, person.getPerson_id());

            int rowsUpdated = pstmt.executeUpdate();
            System.out.println("\n Antal rader uppdaterade: " + rowsUpdated);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sqlDelete = "DELETE FROM person WHERE person_id = ?";
        Connection conn = DatabaseConnection.getInstance().getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(sqlDelete)) {
            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();
            System.out.println("\nAntal rader borttagna: " + rowsDeleted);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
