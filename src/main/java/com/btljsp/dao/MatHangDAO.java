package com.btljsp.dao;

import com.btljsp.model.MatHang;
import com.btljsp.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MatHangDAO {

    public List<MatHang> getAll() {
        String sql = "SELECT id, ten, don_vi, ton_kho FROM MatHang"; // Ä‘á»•i tÃªn báº£ng/cá»™t theo DB cá»§a báº¡n
        List<MatHang> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MatHang m = new MatHang();
                m.setId(rs.getInt("id"));
                m.setTen(rs.getString("ten"));
                m.setDonVi(rs.getString("don_vi"));
                m.setTonKho(rs.getInt("ton_kho"));
                list.add(m);
            }
        } catch (SQLException e) {
            // gÃ³i láº¡i thÃ nh unchecked Ä‘á»ƒ khá»i pháº£i khai bÃ¡o throws á»Ÿ trÃªn
            throw new RuntimeException("Lá»—i truy váº¥n danh sÃ¡ch Máº·t HÃ ng", e);
        }
        return list;
    }
}
