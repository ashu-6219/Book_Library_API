package com.library.dao;

import com.library.model.Book;
import com.library.util.DBUtil;

import java.sql.*;
public class BookDAO {
    public void addBook(Book book){
        String sql = "INSERT INTO books(title, author, genre) VALUES(?, ?, ?)";
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre());
            ps.executeUpdate();
            System.out.println("Book Added Successfully.");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void viewBooks(){
        String sql = "SELECT * FROM books";
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        rs.getString("author") + " | " +
                        rs.getString("genre")
                );
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void viewBook(int id){
        String sql = "SELECT * FROM books WHERE id = ?";
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("title") + " | " +
                                rs.getString("author") + " | " +
                                rs.getString("genre")
                );
            }else {
                System.out.println("Book not found with ID: " + id);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id=?";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Book Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
