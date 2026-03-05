package com.app.dao;

import com.app.model.Note;
import com.app.util.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    public List<Note> findByUser(int userId) {
        String sql = "SELECT id,user_id,title,content FROM notes WHERE user_id=? ORDER BY id DESC";
        List<Note> list = new ArrayList<>();

        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Note n = new Note();
                    n.setId(rs.getInt("id"));
                    n.setUserId(rs.getInt("user_id"));
                    n.setTitle(rs.getString("title"));
                    n.setContent(rs.getString("content"));
                    list.add(n);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void add(int userId, String title, String content) {
        String sql = "INSERT INTO notes(user_id,title,content) VALUES(?,?,?)";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setString(2, title);
            ps.setString(3, content);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public Note findOne(int noteId, int userId) {
        String sql = "SELECT id,user_id,title,content FROM notes WHERE id=? AND user_id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, noteId);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Note n = new Note();
                n.setId(rs.getInt("id"));
                n.setUserId(rs.getInt("user_id"));
                n.setTitle(rs.getString("title"));
                n.setContent(rs.getString("content"));
                return n;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void update(int noteId, int userId, String title, String content) {
        String sql = "UPDATE notes SET title=?, content=? WHERE id=? AND user_id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, title);
            ps.setString(2, content);
            ps.setInt(3, noteId);
            ps.setInt(4, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void delete(int noteId, int userId) {
        String sql = "DELETE FROM notes WHERE id=? AND user_id=?";
        try (Connection con = DB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, noteId);
            ps.setInt(2, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}