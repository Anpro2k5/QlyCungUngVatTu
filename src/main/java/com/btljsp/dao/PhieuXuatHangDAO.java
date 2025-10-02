package com.btljsp.dao;

import com.btljsp.utils.DBConnection;
import com.btljsp.model.PhieuXuatHang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PhieuXuatHangDAO {

    public List<PhieuXuatHang> getAll() throws SQLException {
        List<PhieuXuatHang> list = new ArrayList<>();

        String sql = "SELECT id, ma_phieu, ngay_xuat, ghi_chu FROM phieu_xuat_hang";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PhieuXuatHang p = new PhieuXuatHang();
                p.setId(rs.getInt("id"));
                p.setMaPhieu(rs.getString("ma_phieu"));
                p.setNgayXuat(rs.getDate("ngay_xuat")); // java.sql.Date
                p.setGhiChu(rs.getString("ghi_chu"));
                list.add(p);
            }
        }
        return list;
    }
}
