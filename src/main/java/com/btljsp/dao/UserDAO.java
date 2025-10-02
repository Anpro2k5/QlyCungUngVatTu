package com.btljsp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.btljsp.model.User;
import com.btljsp.utils.DBConnection;

public class UserDAO {
    private Connection externalConn;

    public UserDAO() {}
    public UserDAO(Connection conn) { this.externalConn = conn; }

    private Connection getConn() throws SQLException {
        if (externalConn != null && !externalConn.isClosed()) return externalConn;
        return DBConnection.getConnection();
    }

    // ---- ĐĂNG NHẬP (dùng user_id AS id) ----
    public User login(String username, String password) {
        String sql = "SELECT user_id AS id, nhanvien_id, username, password, role " +
                     "FROM users WHERE username=? AND password=?";
        try (Connection con = getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setNhanvienId(rs.getInt("nhanvien_id"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi login", e);
        }
        return null;
    }

    // (giữ 3 method này để các servlet khác không lỗi biên dịch)
    public int addUser(User u) {
        String sql = "INSERT INTO users (nhanvien_id, username, password, role) VALUES (?,?,?,?)";
        try (Connection con = getConn();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, u.getNhanvienId());
            ps.setString(2, u.getUsername());
            ps.setString(3, u.getPassword());
            ps.setString(4, u.getRole());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        int id = keys.getInt(1);
                        u.setId(id);
                        return id;
                    }
                }
            }
            return affected;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi thêm user", e);
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM users WHERE user_id=?";
        try (Connection con = getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi xóa user", e);
        }
    }

    public List<User> getAllUsers() {
        String sql = "SELECT user_id AS id, nhanvien_id, username, role FROM users ORDER BY user_id";
        List<User> list = new ArrayList<>();
        try (Connection con = getConn();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setNhanvienId(rs.getInt("nhanvien_id"));
                u.setUsername(rs.getString("username"));
                u.setRole(rs.getString("role"));
                list.add(u);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi lấy danh sách user", e);
        }
        return list;
    }
}
