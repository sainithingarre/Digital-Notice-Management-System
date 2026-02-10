package com.codegnan.dao;

import com.codegnan.exception.NoticeNotFoundException;
import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Notice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoticeDaoImpl implements NoticeDao {

    @Override
    public int addNotice(Notice notice) throws NoticeNotFoundException {
        String sql = "INSERT INTO notices(id, title, category, message) VALUES(?,?,?,?)";
        int rowsAffected = 0;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notice.getId());
            ps.setString(2, notice.getTitle());
            ps.setString(3, notice.getCategory());
            ps.setString(4, notice.getMessage());

            rowsAffected = ps.executeUpdate();
            System.out.println("Notice added: " + notice.getTitle());

        } catch (SQLException e) {
            throw new NoticeNotFoundException("Error adding notice: " + e.getMessage());
        }

        return rowsAffected;
    }

    @Override
    public List<Notice> getAllNotices() throws NoticeNotFoundException {
        List<Notice> list = new ArrayList<>();
        String sql = "SELECT * FROM notices";

        try (Connection con = ConnectionFactory.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Notice notice = new Notice();
                notice.setId(rs.getInt("id"));
                notice.setTitle(rs.getString("title"));
                notice.setCategory(rs.getString("category"));
                notice.setMessage(rs.getString("message"));
                list.add(notice);
            }

        } catch (SQLException e) {
            throw new NoticeNotFoundException("Error fetching notices: " + e.getMessage());
        }

        return list;
    }

    @Override
    public int updateNotice(Notice notice) throws NoticeNotFoundException {
        String sql = "UPDATE notices SET title = ?, category = ?, message = ? WHERE id = ?";
        int rowsAffected = 0;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, notice.getTitle());
            ps.setString(2, notice.getCategory());
            ps.setString(3, notice.getMessage());
            ps.setInt(4, notice.getId());

            rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new NoticeNotFoundException("Notice not found with ID: " + notice.getId());
            } else {
                System.out.println("Notice updated: " + notice.getId());
            }

        } catch (SQLException e) {
            throw new NoticeNotFoundException("Error updating notice: " + e.getMessage());
        }

        return rowsAffected;
    }

    @Override
    public int deleteNotice(int id) throws NoticeNotFoundException {
        String sql = "DELETE FROM notices WHERE id = ?";
        int rowsAffected = 0;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            rowsAffected = ps.executeUpdate();

            if (rowsAffected == 0) {
                throw new NoticeNotFoundException("Notice not found with ID: " + id);
            } else {
                System.out.println("Notice deleted with ID: " + id);
            }

        } catch (SQLException e) {
            throw new NoticeNotFoundException("Error deleting notice: " + e.getMessage());
        }

        return rowsAffected;
    }
}
