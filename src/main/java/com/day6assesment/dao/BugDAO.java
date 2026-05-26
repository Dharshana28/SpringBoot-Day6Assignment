package com.day6assesment.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.day6assesment.models.*;
import com.day6assesment.util.*;

public class BugDAO {

    public void insertBug(Bug bug) {

        String query =
                "INSERT INTO bugs(title,severity,assigned_to,status) VALUES(?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getSeverity());
            ps.setString(3, bug.getAssignedTo());
            ps.setString(4, "Open");

            ps.executeUpdate();

            System.out.println("Bug inserted into database");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void getAllBugs() {

        String query = "SELECT * FROM bugs";

        try (Connection conn = DBUtil.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(query);

             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== BUGS FROM DATABASE =====");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | "
                                + rs.getString("title") + " | "
                                + rs.getString("severity") + " | "
                                + rs.getString("assigned_to") + " | "
                                + rs.getString("status")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void updateStatus(int id, String newStatus) {

        String query =
                "UPDATE bugs SET status=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            ps.setString(1, newStatus);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Bug status updated");
            } else {

                System.out.println("Bug not found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteBug(int id) {

        String query = "DELETE FROM bugs WHERE id=?";

        try (Connection conn = DBUtil.getConnection();

             PreparedStatement ps =
                     conn.prepareStatement(query)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Bug deleted");
            } else {

                System.out.println("Bug not found");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
