package com.day6project.dao;

import com.day6project.models.Bug;
import com.day6project.util.DBUtil;

import java.sql.*;

public class BugDAO {

    public void insertBug(Bug bug) {

        String query = "INSERT INTO bbugs(title,severity,assigned_to,status) VALUES(?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, bug.getTitle());
            pstmt.setString(2, bug.getSeverity());
            pstmt.setString(3, bug.getAssignedTo());
            pstmt.setString(4, "Open");

            pstmt.executeUpdate();

            System.out.println("Bug inserted into database.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        String query = "SELECT * FROM bbugs";

        try (Connection conn = DBUtil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("severity") + " | " +
                                rs.getString("assigned_to") + " | " +
                                rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String newStatus) {

        String query = "UPDATE bbugs SET status=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Status updated.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        String query = "DELETE FROM bbugs WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Bug deleted.");
            } else {
                System.out.println("Bug not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}