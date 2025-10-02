package com.btljsp.model;

public class MatHang {
    private int id;
    private String ten;
    private String donVi;   // Ä‘Æ¡n vá»‹ tÃ­nh (vd: cÃ¡i, kg,â€¦)
    private int tonKho;

    public MatHang() {}

    public MatHang(int id, String ten, String donVi, int tonKho) {
        this.id = id;
        this.ten = ten;
        this.donVi = donVi;
        this.tonKho = tonKho;
    }

    // id
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    // ten
    public String getTen() {
        return ten;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }

    // donVi
    public String getDonVi() {
        return donVi;
    }
    public void setDonVi(String donVi) {
        this.donVi = donVi;
    }

    // tonKho
    public int getTonKho() {
        return tonKho;
    }
    public void setTonKho(int tonKho) {
        this.tonKho = tonKho;
    }

    @Override
    public String toString() {
        return "MatHang{id=" + id +
               ", ten='" + ten + '\'' +
               ", donVi='" + donVi + '\'' +
               ", tonKho=" + tonKho +
               '}';
    }
}
