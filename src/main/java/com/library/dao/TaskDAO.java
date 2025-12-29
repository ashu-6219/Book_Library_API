package com.library.dao;

import com.library.model.Task;
import com.library.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TaskDAO {

    public void addTask(Task task) {
        String sql = "INSERT INTO tasks(title, description, category, status, book_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getCategory());
            ps.setString(4, task.getStatus());
            ps.setInt(5, task.getBookId());

            ps.executeUpdate();
            System.out.println("Task Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTasks() {
        String sql = "SELECT * FROM tasks";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
