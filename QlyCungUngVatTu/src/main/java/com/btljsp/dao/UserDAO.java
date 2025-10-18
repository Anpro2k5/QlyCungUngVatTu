package com.btljsp.dao;

import com.btljsp.model.User;
import com.btljsp.utils.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // Cho phép truyền sẵn Connection nếu cần (tuỳ chọn)
    private Connection externalConn;

    public UserDAO() {}
    public UserDAO(Connection conn) { this.externalConn = conn; }

    private Connection getConn() throws SQLException {
        if (externalConn != null && !externalConn.isClosed()) return externalConn;
        return DBConnection.getConnection();
    }

    /** Đăng nhập theo bảng users: user_id, username, password, role, nhanvien_id */
    public User login(String username, String password) {
        final String sql =
            "SELECT user_id AS id, nhanvien_id, username, password, role " +
            "FROM users WHERE username=? AND password=?";

        try (Connection con = getConn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));                // alias từ user_id
                    u.setNhanvienId(rs.getInt("nhanvien_id"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));  // nếu model có
                    u.setRole(rs.getString("role"));
                    return u;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lỗi login", e);
        }
        return null;
    }
}
