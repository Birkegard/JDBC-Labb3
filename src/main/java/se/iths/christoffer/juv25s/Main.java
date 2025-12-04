package se.iths.christoffer.juv25s;

import se.iths.christoffer.juv25s.dao.PersonDAO;
import se.iths.christoffer.juv25s.dao.PersonDAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {

        String sql = "SELECT * FROM person";
        String sql2 = "SELECT * FROM person WHERE income > ?";
        String sqlUpdate = "UPDATE person SET first_name = ? WHERE person_id = ?";
        String sqlInsert = "INSERT INTO person (first_name, last_name, dob, income) VALUES (?, ?, ?, ?)";
        String sqlDelete = "DELETE FROM person WHERE person_id = ?";

        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             PreparedStatement pstmt2 = conn.prepareStatement(sql2);
             PreparedStatement pstmt3 = conn.prepareStatement(sqlUpdate);
             PreparedStatement pstmt4 = conn.prepareStatement(sqlInsert);
             PreparedStatement pstmt5 = conn.prepareStatement(sqlDelete)) {

            System.out.println("Anslutning etablerad");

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

            pstmt2.setDouble(1, 25000.0);

            try (ResultSet rs2 = pstmt2.executeQuery()) {
                while (rs2.next()) {
                    int id2 = rs2.getInt("person_id");
                    String first2 = rs2.getString("first_name");
                    String last2 = rs2.getString("last_name");
                    java.sql.Date dob2 = rs2.getDate("dob");
                    double income2 = rs2.getDouble("income");

                    System.out.println("\n" + id2 + ": " + first2 + " " + last2 + " - " + dob2 + " - " + income2);
                }
            }

            pstmt3.setString(1, "Chrille");
            pstmt3.setInt(2, 1);

            int rowsUpdated = pstmt3.executeUpdate();
            System.out.println("\nAntal rader uppdaterade: " + rowsUpdated);

            pstmt4.setString(1, "Jonas");
            pstmt4.setString(2, "Jonsson");
            pstmt4.setDate(3, java.sql.Date.valueOf("1951-12-02"));
            pstmt4.setDouble(4, 69000.0);

            int rowsInserted = pstmt4.executeUpdate();
            System.out.println("\nAntal rader infogade: " + rowsInserted);

            pstmt5.setInt(1, 6);

            int rowsDeleted = pstmt5.executeUpdate();
            System.out.println("\nAntal rader borttagna: " + rowsDeleted);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
