package com.btljsp.model;

import java.sql.Date;

public class PhieuXuatHang {
    private int id;
    private String maPhieu;
    private Date ngayXuat;
    private String ghiChu;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMaPhieu() { return maPhieu; }
    public void setMaPhieu(String maPhieu) { this.maPhieu = maPhieu; }

    public Date getNgayXuat() { return ngayXuat; }
    public void setNgayXuat(Date ngayXuat) { this.ngayXuat = ngayXuat; }

    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
}
