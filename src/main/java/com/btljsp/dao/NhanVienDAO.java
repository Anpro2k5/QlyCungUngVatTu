package com.btljsp.dao;

import com.btljsp.model.NhanVien;
import com.btljsp.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {

    /**
     * Láº¥y táº¥t cáº£ nhÃ¢n viÃªn.
     * CHÃš Ã: Ä‘á»•i tÃªn báº£ng/cá»™t cho Ä‘Ãºng CSDL cá»§a báº¡n.
     * VÃ­ dá»¥ dÆ°á»›i Ä‘Ã¢y giáº£ Ä‘á»‹nh báº£ng 'nhanvien' cÃ³ cá»™t: id, ho_ten, chuc_vu.
     */
    public List<NhanVien> getAll() {
        List<NhanVien> list = new ArrayList<>();
        String sql = "SELECT id, ho_ten, chuc_vu FROM nhanvien";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                NhanVien nv = new NhanVien();
                // Cáº§n cÃ¡c setter tÆ°Æ¡ng á»©ng trong model NhanVien:
                // setId(int), setHoTen(String), setChucVu(String)
                nv.setId(rs.getInt("id"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setChucVu(rs.getString("chuc_vu"));
                list.add(nv);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Lá»—i láº¥y danh sÃ¡ch nhÃ¢n viÃªn", e);
        }
        return list;
    }
}
