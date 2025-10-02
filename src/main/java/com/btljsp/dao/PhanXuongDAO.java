package com.btljsp.dao;

import com.btljsp.model.PhanXuong;
import com.btljsp.utils.DBConnection;
import java.sql.*;
import java.util.*;

public class PhanXuongDAO {
    private final Connection conn;
    public PhanXuongDAO() { this.conn = null; }
    public PhanXuongDAO(Connection conn) { this.conn = conn; }
    private Connection useConn() throws SQLException { return (conn != null) ? conn : DBConnection.getConnection(); }

    public List<PhanXuong> findAll() throws SQLException {
        String sql = "SELECT id, ten, mota FROM phanxuong ORDER BY ten ASC";
        List<PhanXuong> list = new ArrayList<>();
        try (Connection c = useConn(); PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                PhanXuong px = new PhanXuong();
                px.setId(rs.getInt("id"));
                px.setTen(rs.getString("ten"));
                px.setMoTa(rs.getString("mota"));   // ÃƒÂ¢Ã¢â‚¬Â Ã‚Â cÃƒÂ¡Ã‚ÂºÃ‚Â§n getter/setter trong model
                list.add(px);
            }
        }
        return list;
    }
    public List<PhanXuong> getAll() throws SQLException { return findAll(); } // ÃƒÂ¢Ã¢â‚¬Â Ã‚Â alias

    public PhanXuong findById(int id) throws SQLException {
        String sql = "SELECT id, ten, mota FROM phanxuong WHERE id = ?";
        try (Connection c = useConn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    PhanXuong px = new PhanXuong();
                    px.setId(rs.getInt("id"));
                    px.setTen(rs.getString("ten"));
                    px.setMoTa(rs.getString("mota"));
                    return px;
                }
            }
        }
        return null;
    }

    public int insert(PhanXuong px) throws SQLException {
        String sql = "INSERT INTO phanxuong (ten, mota) VALUES (?, ?)";
        try (Connection c = useConn(); PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, px.getTen());
            ps.setString(2, px.getMoTa());
            int affected = ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) { if (keys.next()) px.setId(keys.getInt(1)); }
            return affected;
        }
    }

    public int update(PhanXuong px) throws SQLException {
        String sql = "UPDATE phanxuong SET ten = ?, mota = ? WHERE id = ?";
        try (Connection c = useConn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, px.getTen());
            ps.setString(2, px.getMoTa());
            ps.setInt(3, px.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM phanxuong WHERE id = ?";
        try (Connection c = useConn(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
}


